# Task 1 – Simple Spring Controller

This is a basic Spring Boot controller with 2 pages:

* `/` (index)
* `/greeting`

---
## Controller Code

```
public class HelloController {

    @GetMapping(value = "/")
    public String hello() {
        return "Hello Vistula, This is my first Spring Controller!";
    }

    @GetMapping(value = "/greeting")
    public String greeting(@RequestParam(name = "name", required = false) String name, Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }
}
```
## Index Page (`/`)

- URL: `http://localhost:8080/`
- Method: `hello()` 
- When you open `/`, the `hello()` method runs
- It returns a string

![1.png](img/1.png)

## Greeting Page (`/greeting`)

- URL:`http://localhost:8080/greeting?name=Amal`
- Takes the `name` from the URL
- Saves it in the model
- Returns `"greeting"`
- Then Spring looks for `templates/greeting.html`

![2.png](img/2.png)