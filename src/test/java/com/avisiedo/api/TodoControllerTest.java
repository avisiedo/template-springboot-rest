@WebMvcTest(TodoController.class)
class TodoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturn201WhenCreatingTodo() throws Exception {
        mockMvc.perform(post("/api/v1/todos")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Shopping\",\"state\":\"pending\"}")
            )
            .andExcept(status().isCreated()
        );
    }
}
