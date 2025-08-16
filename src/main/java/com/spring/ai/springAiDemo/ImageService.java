package com.spring.ai.springAiDemo;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.ai.openai.api.OpenAiImageApi;
import org.springframework.stereotype.Service;

@Service
public class ImageService {

    private final OpenAiImageModel openaiimagemodel;

    public ImageService(OpenAiImageModel openaiimagemodel) {
        this.openaiimagemodel = openaiimagemodel;
    }


    public ImageResponse generateImage(String prompt) {
        return openaiimagemodel.call(
                new ImagePrompt(prompt
                , OpenAiImageOptions
                        .builder()
                        .model("dall-e-2")
                        .width(1024)
                        .height(1024)
                        .build())
        );
    }
}
