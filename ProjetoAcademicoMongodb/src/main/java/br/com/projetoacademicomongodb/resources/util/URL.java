/**
 *
 */
package br.com.projetoacademicomongodb.resources.util;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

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
	
	public static Date converterData(String textoData, Date valorPadrao) {
	    if (textoData == null || textoData.isBlank()) {
	        return valorPadrao;
	    }
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	    sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
	    try {
	        return sdf.parse(textoData);
	    } catch (ParseException e) {
	        return valorPadrao;
	    }
	}

}
