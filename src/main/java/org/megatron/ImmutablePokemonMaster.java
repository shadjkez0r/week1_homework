package org.megatron;


import java.util.Objects;

// 1. запрещяаем наследование
public final class ImmutablePokemonMaster {
    // 2. делаем все поля private final
    private final String name;
    private final Pokemon pokemon;

    public ImmutablePokemonMaster(String name, Pokemon pokemon) {
        if (pokemon == null) {
            throw new IllegalArgumentException("pokemon must not be null");
        }
        this.name = name;

        // 3. создаем свой объект
        this.pokemon = new Pokemon(pokemon);


    }

    // 4. никаких сеттеров, только геттеры
    public String getName() {
        return name;
    }

    public Pokemon getPokemon() {
        // 5. в геттере возвращаем копию объекта
        return new Pokemon(this.pokemon);
    }

    @Override
    public String toString() {
        return "ImmutablePokemonMaster{" + "name='" + name + '\'' + ", pokemon=" + pokemon + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ImmutablePokemonMaster that = (ImmutablePokemonMaster) o;
        return Objects.equals(name, that.name) && Objects.equals(pokemon, that.pokemon);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, pokemon);
    }
}
