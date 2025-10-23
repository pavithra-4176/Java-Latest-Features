package com.example.java9.java13;

public class TextBlockExamples {
    public static void main(String[] args) {
        String json = """
                      {
                          "name": "Alice",
                          "age": 25,
                          "city": "New York"
                      }
                      """;
 
        System.out.println(json);
 
        String html = """
                      <html>
                          <body>
                              <h1>Hello World</h1>
                          </body>
                      </html>
                      """;
 
        System.out.println(html);
    }
}