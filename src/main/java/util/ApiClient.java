
package util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiClient {

	public static String debugCode(String code) {

		try {

			
			String apiKey = "";

			
			String apiUrl = "https://api.groq.com/openai/v1/chat/completions";

			URL url = new URL(apiUrl);

			HttpURLConnection con = (HttpURLConnection) url.openConnection();

			con.setRequestMethod("POST");

			con.setRequestProperty("Authorization", "Bearer " + apiKey);

			con.setRequestProperty("Content-Type", "application/json");

			con.setDoOutput(true);

			code = code.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");

			String jsonInput = """
					{
					  "model":"llama-3.3-70b-versatile",
					  "messages":[
					    {
					      "role":"system",
					      "content":"You are an AI code debugger. First identify the programming language. Then find errors and fix them. Return response exactly in this format: ERROR_EXPLANATION: <error details> CORRECTED_CODE: <corrected code in the same programming language>. Do not convert code to another language. Do not use markdown."
					    },
					    {
					      "role":"user",
					      "content":"Analyze this code, identify its language, explain the errors, and return corrected code in the same language:\\n%s"
					    }
					  ],
					  "temperature":0.2
					}
					"""
					.formatted(code);

			OutputStream os = con.getOutputStream();

			os.write(jsonInput.getBytes("UTF-8"));

			os.flush();
			os.close();

			int responseCode = con.getResponseCode();

			System.out.println("Response Code: " + responseCode);

			BufferedReader br;

			if (responseCode == 200) {

				br = new BufferedReader(new InputStreamReader(con.getInputStream()));

			} else {

				br = new BufferedReader(new InputStreamReader(con.getErrorStream()));
			}

			String line;

			StringBuilder response = new StringBuilder();

			while ((line = br.readLine()) != null) {

				response.append(line);
			}

			br.close();

			System.out.println(response);

			JsonObject jsonObject = JsonParser.parseString(response.toString()).getAsJsonObject();

			if (!jsonObject.has("choices")) {

				return response.toString();
			}

			JsonArray choices = jsonObject.getAsJsonArray("choices");

			JsonObject firstChoice = choices.get(0).getAsJsonObject();

			JsonObject message = firstChoice.getAsJsonObject("message");

			String aiResponse = message.get("content").getAsString();

			return aiResponse;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "Failed to debug code";
	}
}
