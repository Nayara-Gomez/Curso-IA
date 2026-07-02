package com.tuempresa.insurecar.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 */

public class insurecar {

	public static void main(String[] args) throws Exception {
		DBServer.start("insurecar-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("insurecar"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
