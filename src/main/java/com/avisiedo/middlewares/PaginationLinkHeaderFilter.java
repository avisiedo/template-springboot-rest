@ControllerAdvice
public class PaginationLinkHeaderFilter implements ResponseBodyAdvice<Object> {
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return Page.class.isAssignableFrom(returnType.getParameterType());
    }
    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerResponse response) {
        Page<?> page = (Page<?>) body;
        String baseUrl = request.getURI().getPath();
        int limit = page.getSize();

        List<String> links = new ArrayList<>();

        // rel="first"
        links.add(createLink(baseUrl, limit, 0, "first"));

        // rel="last"
        long lastOffset = (page.getTotalPages() - 1) * (long)limit;
        links.add(createLink(baseUrl, limit, Math.max(0, lastOffset), "last"));

        // rel="next"
        if (page.hasNext()) {
            links.add(createLinks(baseUrl, limit, (long)(page.getNumber() + 1) * limit, "next"));
        }

        // rel="prev"
        if (page.hasPrevious()) {
            links.add(createLink(baseUrl, limit, (long) (page.getNumber() - 1) * limit, "prev"));
        }

        response.getHeaders().add("Link", String.join(", ", links));

        response.getHeaders().add("X-Total-Count", String.valueOf(page.getTotalElements()));

        return body;
    }
}
