/*
 * SPDX-FileCopyrightText: Copyright © 2017 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.webwolf;

import jakarta.annotation.PostConstruct;
import java.io.File;
import org.owasp.webgoat.container.UserInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfiguration implements WebMvcConfigurer {

  @Value("${webwolf.fileserver.location}")
  private String fileLocation;

  @Override
  public void addResourceHandlers(ResourceHandlerRegistry registry) {
    // Validate fileLocation here before use
    String safeLocation = validateFileLocation(fileLocation);
    registry.addResourceHandler("/files/**").addResourceLocations("file:///" + safeLocation + "/");

    registry.addResourceHandler("/css/**").addResourceLocations("classpath:/webwolf/static/css/");
    registry.addResourceHandler("/js/**").addResourceLocations("classpath:/webwolf/static/js/");
    registry
        .addResourceHandler("/images/**")
        .addResourceLocations("classpath:/webwolf/static/images/");
  }

  @Override
  public void addViewControllers(ViewControllerRegistry registry) {
    registry.addViewController("/login").setViewName("webwolf-login");
    registry.addViewController("/home").setViewName("home");
    registry.addViewController("/").setViewName("home");
  }

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(new UserInterceptor());
  }

  @PostConstruct
  public void createDirectory() {
    File file = new File(fileLocation);
    if (!file.exists()) {
      file.mkdirs();
    }
  }

  // Helper method to validate fileLocation
  private String validateFileLocation(String location) {
    try {
      // Define a base directory for allowed files
      File baseDir = new File(System.getProperty("user.home"), "webwolf_files");
      File canonicalBase = baseDir.getCanonicalFile();
      File canonicalLocation = new File(location).getCanonicalFile();
      if (!canonicalLocation.getPath().startsWith(canonicalBase.getPath())) {
        throw new IllegalArgumentException("Invalid file location: " + location);
      }
      return canonicalLocation.getPath();
    } catch (Exception e) {
      throw new IllegalArgumentException("Invalid file location: " + location, e);
    }
  }
}