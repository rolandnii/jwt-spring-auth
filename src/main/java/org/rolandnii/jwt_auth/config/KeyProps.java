package org.rolandnii.jwt_auth.config;

import java.security.PrivateKey;
import java.security.PublicKey;
//import java.security.interfaces.RSAPublicKey;

//@ConfigurationProperties(prefix = "rsa")
public record KeyProps (PublicKey publicKey, PrivateKey privateKey) {

}