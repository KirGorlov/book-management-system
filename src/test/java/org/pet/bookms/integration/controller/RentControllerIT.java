package org.pet.bookms.integration.controller;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.pet.bookms.database.entity.Role;
import org.pet.bookms.database.repository.UserRepository;
import org.pet.bookms.integration.IntegrationTestBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class RentControllerIT extends IntegrationTestBase {

    @Autowired
    private UserRepository userRepository;

    @Test
    void isRentBookSuccessful() throws Exception {
        String adminToken = registerAndLoginAdmin(
                "admin@gmail.com", "admin-password");

        Long authorId = createAuthor(adminToken);
        Long bookId = createBook(adminToken, authorId);

        String userToken = registerAndLogin(
                "user@gmail.com", "user-password");

        mockMvc.perform(post("/api/rents")
                .header("Authorization", "Bearer " + userToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "bookId": %d
                    }
                """.formatted(bookId)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.bookId").value(bookId))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void isReturnBookSuccessful() throws Exception {
        String userToken = registerAndLogin("user@gmail.com", "user-password");

        String adminToken = registerAndLoginAdmin(
                "admin@gmail.com", "admin-password");
        Long authorId = createAuthor(adminToken);
        Long bookId = createBook(adminToken, authorId);

        // rent book
        MvcResult rentResult = mockMvc.perform(post("/api/rents")
                .header("Authorization", "Bearer " + userToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "bookId": %d,
                        "rentalDays": 7
                    }
                """.formatted(bookId)))
                .andExpect(status().isCreated())
                .andReturn();

        Number jsonId = JsonPath.read(
                rentResult.getResponse().getContentAsString(),
                "$.id"
        );

        Long rentId = jsonId.longValue();

        // is success return
        mockMvc.perform(post("/api/rents/{id}/return", rentId)
                .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(rentId))
                .andExpect(jsonPath("$.status").value("RETURNED"))
                .andExpect(jsonPath("$.returnDate").exists());

        // available copies again max
        mockMvc.perform(get("/api/books/{id}", bookId)
                .header("Authorization", "Bearer " + userToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.availableCopies").value(3));
    }

    protected Long createAuthor(String token) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/authors")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "fullName": "Robert Martin",
                                "birthDate": "1952-12-05"
                            }
                        """))
                        .andExpect(status().isCreated())
                        .andReturn();

        Number id = JsonPath.read(
                result.getResponse().getContentAsString(),
                "$.id"
        );

        return id.longValue();
    }

    protected Long createBook(String token, Long authorId) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/books")
                .header("Authorization", "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "title": "Clean code",
                        "genre": "Programming",
                        "publicationYear": 2018,
                        "totalCopies": 3,
                        "authorIds": [%d]
                    }
                """.formatted(authorId)))
                .andExpect(status().isCreated())
                .andReturn();

        Number id = JsonPath.read(
                result.getResponse().getContentAsString(),
                "$.id"
        );
        return id.longValue();
    }

    private String registerAndLogin(String email, String password)
            throws Exception {
        // register user
        mockMvc.perform(post("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "email": "%s",
                        "password": "%s"
                    }
                """.formatted(email, password)))
                .andExpect(status().isCreated());

        // login user
        MvcResult result = mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "email": "%s",
                        "password": "%s"
                    }
                """.formatted(email, password)))
                .andExpect(status().isOk())
                .andReturn();

        return JsonPath.read(
                result.getResponse().getContentAsString(),
                "$.token"
        );
    }

    protected String registerAndLoginAdmin(String email, String password)
        throws Exception {
        String token = registerAndLogin(email, password);

        userRepository.findByEmail(email)
                .ifPresent(user -> {
                    user.setRole(Role.ADMIN);
                    userRepository.save(user);
                });

        return token;
    }
}