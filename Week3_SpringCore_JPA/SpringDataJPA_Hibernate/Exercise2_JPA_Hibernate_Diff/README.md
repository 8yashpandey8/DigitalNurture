# Exercise 2 – JPA vs Hibernate vs Spring Data JPA

## What They Are

### JPA (Jakarta Persistence API)
- A **specification** (set of interfaces and annotations) – not an implementation
- Defined in `jakarta.persistence.*`
- Annotations: `@Entity`, `@Table`, `@Id`, `@Column`, `@OneToMany`, etc.
- `EntityManager` is the core API for persistence operations

### Hibernate
- The most popular **JPA implementation**
- Adds extra features beyond JPA: `@DynamicUpdate`, `@Formula`, Hibernate-specific types
- Uses `SessionFactory` and `Session` as its native API
- Spring Boot uses Hibernate as default JPA provider

### Spring Data JPA
- A **Spring abstraction layer** built on top of JPA
- Provides `JpaRepository` (= `CrudRepository` + pagination + sorting)
- Auto-implements repositories from interface declarations
- Query derivation from method names: `findByNameAndCity(String, String)`
- `@DataJpaTest` for slice testing

## Comparison Table

| Feature | JPA | Hibernate | Spring Data JPA |
|---|---|---|---|
| Type | Specification | Implementation | Abstraction |
| API | EntityManager | Session | JpaRepository |
| Setup | Manual | Manual | Auto-configured |
| CRUD | Manual code | Manual code | Auto-generated |
| Query | JPQL | HQL/JPQL | Method names / @Query |
| Transactions | @Transactional | @Transactional | @Transactional |

## Code Examples

### Pure JPA (EntityManager)
```java
@PersistenceContext EntityManager em;

public Country findByCode(String code) {
    return em.createQuery("SELECT c FROM Country c WHERE c.code = :code", Country.class)
             .setParameter("code", code)
             .getSingleResult();
}
```

### Hibernate (Session)
```java
@Autowired SessionFactory sessionFactory;

public Country findByCode(String code) {
    try (Session session = sessionFactory.openSession()) {
        return session.createQuery("FROM Country WHERE code = :code", Country.class)
                      .setParameter("code", code)
                      .uniqueResult();
    }
}
```

### Spring Data JPA (Repository)
```java
@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    Optional<Country> findByCode(String code); // auto-implemented!
}
```

## When to Use What
- **JPA only**: When you need portability across JPA providers
- **Hibernate direct**: When you need Hibernate-specific features
- **Spring Data JPA**: Most Spring Boot applications – maximizes productivity
