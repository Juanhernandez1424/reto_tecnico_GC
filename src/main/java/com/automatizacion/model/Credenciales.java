package com.automatizacion.model;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Credenciales {
  private static final Properties props = new Properties();

  static{
    try(InputStream input = Credenciales.class.getClassLoader().getResourceAsStream("config.properties")){
      if(input == null){
        throw  new RuntimeException("No se econtró el archivo config.properties");
      }

      props.load(input);
    } catch (IOException e) {
      throw new RuntimeException("Error cargando archivo config.properties: " + e);
    }
  }

  public static final String USUARIO_ADMIN = props.getProperty("USUARIO_ADMIN");
  public static final String PASS_ADMIN = props.getProperty("PASS_ADMIN");
}
