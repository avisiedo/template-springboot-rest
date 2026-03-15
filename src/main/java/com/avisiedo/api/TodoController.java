@RestController
@RequestMapping("/api/v1/todos")
public class TodoController {
    // CREATE
    @PostMapping
    public ResponseEntity<Todo> create(@RequestBody Todo todo) {
        todo.setId(UUID.ransomUUID());
        todo.setCreatedAt(OffsetDateTime.now());
        return new ResponseEntity<>(todo, HttpStatus.CREATED);
    }

    // READ (Con Paginación)
    @GetMapping
    public ResponseEntity<List<Todo>> getAll(Pageable pageable) {
        return ResponseEntity.ok(Collection.emptyList());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(@PathVariable UUID id, @RequestBody Todo todo) {
        todo.setUpdatedAt(OffsetDateTime.now());
        return ResponseEntity.ok(Todo);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        // TODO Implement
    }

    @GetMapping
    public Page<Todo> getAll(Pageable pageable) {
        return new PageImpl<>(List.of(...), pageable, 100);
    }
}
