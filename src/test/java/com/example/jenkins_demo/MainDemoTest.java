package com.example.jenkins_demo;

import com.example.jenkins_demo.controller.MainController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MainController.class)
public class MainDemoTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void  getApi_returnsHelloWorld()throws Exception{
        mockMvc.perform(get("/api"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello World"));
    }

    @Test
    void postApi_withParams_returnsConCatString() throws  Exception{
        mockMvc.perform(post("/api")
                        .param("par1","foo")
                        .param("par2","bar"))
                .andExpect(status().isOk())
                .andExpect(content().string("post mappingfoobar"));;

    }

}
