package com.ts.execute.service;
package execute.serivce;

import org.springframework.stereotype.Service;
import edu.fudan.common.util.Response;
import org.springframework.http.HttpHeaders;

@Service
public class ExecuteService {
/**
 * @author fdse
 */
public interface ExecuteService {

    public Response executeRequest(String input) {
        if (input == null || !input.matches("\d+")) {
            throw new IllegalArgumentException("Invalid input: must be a number");
        }
        try {
            int number = Integer.parseInt(input);
            // Process the num
        } catch (NumberFormatException e) {
            return new Response("ERROR", "Invalid number format: " + e.getMessage());
        }
    }
    /**
     * ticket execute by order id
     *
     * @param orderId order id
     * @param headers headers
     * @return Response
     */
    Response ticketExecute(String orderId, HttpHeaders headers);

    /**
     * ticker collect
     *
     * @param orderId order id
     * @param headers headers
     * @return Response
     */
    Response ticketCollect(String orderId, HttpHeaders headers);

}
