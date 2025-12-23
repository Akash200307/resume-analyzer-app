package com.kenchin.resume_analyzer.resume_analyzer.service;

import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import jakarta.annotation.PostConstruct;

@Service
public class resumeAnalysis {


    private  Client client;
    private  GenerateContentResponse response;

    @PostConstruct
    public void init(){
        this.client=new Client();
    }

    public String analyzer(String jobDescription,String resumeText){
        String prompt="""
                Analyze the following resume text. Provide a JSON response with:
                - "summary": A brief professional summary.
                - "skills": List of key skills extracted.
                - "strengths": Top 3 strengths.
                - "weaknesses": Potential gaps or improvements.
                - "suggestions": 3-5 bullet points for improvement.
                %s
                Resume text:
                %s
                """.formatted(jobDescription.isEmpty()? "" : "Compare against this job description for fit:\n" + jobDescription,
                resumeText);

                response=client.models.generateContent("gemini-3-flash-preview",prompt,null);

                return response.text();
    }

}
