package com.example.movie_description.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.apache.http.HttpException;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class GeminiService {

    private final Client client = new Client();

    public String generateDescription(String title, String rating) throws HttpException, IOException {

        String prompt = "Write a short movie description for a film titled '" +
                title + "' with a rating of " + rating + ".";

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash-lite",
                        prompt,
                        null
                );

        return response.text();
    }
}
