package com.mysblearning.client;

import com.mysblearning.dto.DepartmentInputDTO;
import com.mysblearning.dto.DepartmentOutputDTO;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

public class DepartmentClient {

    public static void main(String[] args) {
try{
        WebClient webClient = WebClient.create("http://localhost:8080/api/v1");

        DepartmentInputDTO dto = new DepartmentInputDTO("ENGINEERING", "10th Floor", "ENG-01");

        DepartmentOutputDTO response = webClient.post()
                .uri("/departments")
                .bodyValue(dto)
                .retrieve()
                .bodyToMono(DepartmentOutputDTO.class)
                .block(); // for non-reactive usage

        System.out.println(response);

    } catch (WebClientResponseException e) {
        System.out.println("HTTP Status: " + e.getRawStatusCode());
        System.out.println("Status Text: " + e.getStatusText());
        System.out.println("Response Body: " + e.getResponseBodyAsString());
    } catch (Exception e) {
        e.printStackTrace();
    }
    }


}
