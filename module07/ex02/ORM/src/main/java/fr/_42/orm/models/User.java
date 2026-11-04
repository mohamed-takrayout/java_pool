package fr._42.orm.models;

import fr._42.orm.logic.OrmColumn;
import fr._42.orm.logic.OrmColumnId;
import fr._42.orm.logic.OrmEntity;

@OrmEntity(table = "users")
public class User {

    @OrmColumnId
    public Integer id;
    @OrmColumn(name = "name")
    public String name;
    @OrmColumn(name = "age", length = 10)
    public Integer age;

    public User() {

    }

    public User(Integer id, String name, Integer age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("User{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", age=").append(age);
        sb.append('}');
        return sb.toString();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
