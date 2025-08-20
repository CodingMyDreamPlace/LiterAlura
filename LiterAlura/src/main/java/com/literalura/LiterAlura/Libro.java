// Libro.java
@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String titulo;
    private String idioma;
    private Integer descargas;
    
    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @JsonAlias("authors")
    @Transient
    private List<AutorData> autoresData;

    // Método para procesar autores después del mapeo JSON
    @PostLoad
    private void procesarAutores() {
        if (autoresData != null && !autoresData.isEmpty()) {
            this.autor = autoresData.get(0).toAutor();
        }
    }
    
    // Clase interna para mapeo JSON
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class AutorData {
        private String name;
        private Integer birth_year;
        private Integer death_year;
        
        public Autor toAutor() {
            Autor autor = new Autor();
            autor.setNombre(this.name);
            autor.setNacimiento(this.birth_year);
            autor.setFallecimiento(this.death_year);
            return autor;
        }
    }
}