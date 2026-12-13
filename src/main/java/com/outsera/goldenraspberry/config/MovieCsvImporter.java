package com.outsera.goldenraspberry.config;

import com.outsera.goldenraspberry.movie.MovieImportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

@Component
public class MovieCsvImporter implements ApplicationRunner {

	private static final Logger log = LoggerFactory.getLogger(MovieCsvImporter.class);

	private final MovieImportService movieImportService;
	private final AwardsProperties awardsProperties;
	private final ResourceLoader resourceLoader;

	public MovieCsvImporter(
			MovieImportService movieImportService,
			AwardsProperties awardsProperties,
			ResourceLoader resourceLoader) {
		this.movieImportService = movieImportService;
		this.awardsProperties = awardsProperties;
		this.resourceLoader = resourceLoader;
	}

	@Override
	public void run(ApplicationArguments args) {
		Resource resource = resourceLoader.getResource(awardsProperties.getCsvLocation());
		int imported = movieImportService.importCsv(resource);
		log.info("Importados {} filmes de {}", imported, awardsProperties.getCsvLocation());
	}

}
