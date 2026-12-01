package ru.dmc3105.sprinttestproject.domain.model.tag;

import jakarta.persistence.*;
import lombok.*;
import ru.dmc3105.sprinttestproject.domain.model.post.Post;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Builder.Default
    @ManyToMany(mappedBy = "tags")
    private Set<Post> posts = new HashSet<>();
}
