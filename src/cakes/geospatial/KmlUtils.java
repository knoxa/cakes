package cakes.geospatial;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.math3.linear.RealVector;

import cakes.category.Maps;

public class KmlUtils {

	public static void addToGeoDictionary(Kml kml, Map<String, Set<String>> dictionary) {
	
	/*
	 * Extend a dictionary of places names. Keys of dictionary map are terms.
	 * Each term maps to a set of preferred names.
	 */
		Map<String, List<RealVector>> geometry = kml.getGeometry();
		Map<String, Set<String>> prefNames = kml.getPrefNames();

		for ( String place: geometry.keySet() ) {
	
			Maps.addMapValue(dictionary, place, place); // the place name is the preferred label
		}
		
		// Also add alternate labels as dictionary terms, with preferred label(s) as value
		for ( String place: prefNames.keySet() ) {
			
			Maps.addMapValues(dictionary, place, prefNames.get(place));
		}
	}

}
