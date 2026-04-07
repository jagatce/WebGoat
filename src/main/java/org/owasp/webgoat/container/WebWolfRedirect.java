/*
 * SPDX-FileCopyrightText: Copyright © 2022 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.container;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequiredArgsConstructor
public class WebWolfRedirect {

  private final ApplicationContext applicationContext;

  @GetMapping("/WebWolf")
  public ModelAndView openWebWolf() {
    // Only allow safe, pre-validated URLs
    var url = applicationContext.getEnvironment().getProperty("webwolf.url");
    if (url == null || !url.startsWith("http://localhost")) {
      throw new IllegalArgumentException("Invalid redirect URL");
    }
    return new ModelAndView("redirect:" + url + "/home");
  }
}