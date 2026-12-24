package rahulshettyacademy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class DataReader {
	
	
	public List<HashMap<String, String>>  getJsonDataToMap() throws IOException
	{
		//Read Json to String
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("src.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json"), StandardCharsets.UTF_8);
		//1st Argument is the path of the Json file
		//2nd Argument is the encoding format we are trying to write the string
	    //String to Hashmap - jackson databind (we will add this dependency in pom.xml)
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		//1st argument is the string content which we want to convert it to HashMap
		//2nd Argument is how we want to convert it, it will create a list of 2 Hashmaps as we have provided set of data in the JSON file
		return data;
		
	}

}
