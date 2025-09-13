package com.automatizacion.pages.page;

public class VariablesCompartidas {
  private static VariablesCompartidas instancia;

  public String sectorCreado = "";
  public String temaCreado = "";
  public String subtemaCreado = "";

  public VariablesCompartidas(){}

  public static VariablesCompartidas getInstancia() {
    if (instancia == null) {
      instancia = new VariablesCompartidas();
    }
    return instancia;
  }
}
