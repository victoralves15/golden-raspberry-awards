package com.outsera.goldenraspberry.movie;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PushbackInputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MovieImportService {

	private static final List<String> REQUIRED_COLUMNS = List.of("year", "title", "studios", "producers", "winner");

	private final MovieRepository movieRepository;

	public MovieImportService(MovieRepository movieRepository) {
		this.movieRepository = movieRepository;
	}

	@Transactional
	public int importCsv(Resource resource) {
		if (!resource.exists()) {
			throw new IllegalStateException("CSV não encontrado: " + resource);
		}
		List<Movie> movies = read(resource);
		movieRepository.saveAll(movies);
		return movies.size();
	}

	private List<Movie> read(Resource resource) {
		CSVFormat format = CSVFormat.DEFAULT.builder()
				.setDelimiter(';')
				.setHeader()
				.setSkipHeaderRecord(true)
				.setIgnoreEmptyLines(true)
				.setIgnoreHeaderCase(true)
				.setTrim(true)
				.build();
		try (Reader reader = new InputStreamReader(stripBom(resource.getInputStream()), StandardCharsets.UTF_8);
				CSVParser parser = CSVParser.parse(reader, format)) {
			requireColumns(parser);
			List<Movie> movies = new ArrayList<>();
			for (CSVRecord record : parser) {
				movies.add(toMovie(record));
			}
			return movies;
		} catch (IOException exception) {
			throw new IllegalStateException("Falha ao ler o CSV de filmes", exception);
		}
	}

	private static void requireColumns(CSVParser parser) {
		Set<String> headers = parser.getHeaderMap().keySet().stream()
				.map(name -> name.toLowerCase(Locale.ROOT).replace("\uFEFF", ""))
				.collect(Collectors.toSet());
		if (!headers.containsAll(REQUIRED_COLUMNS)) {
			throw new IllegalStateException("CSV sem as colunas obrigatórias: " + REQUIRED_COLUMNS);
		}
	}

	private static Movie toMovie(CSVRecord record) {
		int year = parseYear(record);
		String title = record.get("title");
		if (title.isBlank()) {
			throw new IllegalStateException("Título vazio na linha " + record.getRecordNumber());
		}
		String studios = record.get("studios");
		boolean winner = "yes".equalsIgnoreCase(record.get("winner"));
		Movie movie = new Movie(year, title, studios, winner);
		for (String producer : ProducerNames.split(record.get("producers"))) {
			movie.addProducer(producer);
		}
		return movie;
	}

	private static int parseYear(CSVRecord record) {
		try {
			return Integer.parseInt(record.get("year"));
		} catch (NumberFormatException exception) {
			throw new IllegalStateException("Ano inválido na linha " + record.getRecordNumber(), exception);
		}
	}

	private static InputStream stripBom(InputStream input) throws IOException {
		PushbackInputStream pushback = new PushbackInputStream(input, 3);
		byte[] bom = new byte[3];
		int read = pushback.read(bom);
		if (read == 3 && bom[0] == (byte) 0xEF && bom[1] == (byte) 0xBB && bom[2] == (byte) 0xBF) {
			return pushback;
		}
		if (read > 0) {
			pushback.unread(bom, 0, read);
		}
		return pushback;
	}

}
