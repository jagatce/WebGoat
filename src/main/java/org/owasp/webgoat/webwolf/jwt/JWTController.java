/*
 * SPDX-FileCopyrightText: Copyright © 2020 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.webwolf.jwt;

import static org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED_VALUE;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class JWTController {

  @GetMapping("/jwt")
  public ModelAndView jwt() {
    return new ModelAndView("jwt");
  }

  @PostMapping(
      value = "/jwt/decode",
      consumes = APPLICATION_FORM_URLENCODED_VALUE,
      produces = APPLICATION_JSON_VALUE)
  public JWTToken decode(@RequestBody MultiValueMap<String, String> formData) {
    var jwt = formData.getFirst("token");
    // Validate and authenticate secretKey here
    if (!isTrustedSecretKey(formData.getFirst("secretKey"))) {
        throw new SecurityException("Untrusted secret key");
    }
    var secretKey = formData.getFirst("secretKey");
    var jwks = formData.getFirst("jwks");
    return JWTToken.decode(jwt, secretKey, jwks);
  }

  @PostMapping(
      value = "/jwt/encode",
      consumes = APPLICATION_FORM_URLENCODED_VALUE,
      produces = APPLICATION_JSON_VALUE)
  public JWTToken encode(@RequestBody MultiValueMap<String, String> formData) {
    var header = sanitizeHeader(formData.getFirst("header"));
    var payload = sanitizePayload(formData.getFirst("payload"));
    var secretKey = isTrustedSecretKey(formData.getFirst("secretKey")) ? formData.getFirst("secretKey") : null;
    if (secretKey == null) {
        throw new SecurityException("Untrusted secret key");
    }
    return JWTToken.encode(header, payload, secretKey);
  }
}