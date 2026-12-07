/**
 *
 */
package br.com.projetoacademicomongodb.resources.util;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/**
 * Classe responsável em decodificar o parametro de URL
 * @author ac.meloferreira
 *
 */
public class URL {

	public static String dedodeParam(String text) {
		try {
			return URLDecoder.decode(text, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			return "";
		}
	}

}
