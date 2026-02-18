package org.megatron;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


public class ImmutablePokemonMasterTest {
    private Pokemon originalPikachu;
    private ImmutablePokemonMaster ash;

    @BeforeEach
    void setUp() {
        originalPikachu = new Pokemon("Pikachu", "Electric", 1);
        ash = new ImmutablePokemonMaster("Ash", originalPikachu);
    }
    //взлом через конструктор
    @Test
    @DisplayName("Конструктор должен создать копию покемона, чтобы избежать мутации извне")
    void shouldCreateCopyInConstructor() {
        originalPikachu.setName("HackedPikachu");
        originalPikachu.setType("Water");
        originalPikachu.setLevel(99);

        assertThat(originalPikachu)
                .as("Объекты должны быть разными")
                .isNotSameAs(ash.getPokemon());

        assertThat(ash.getPokemon().getName())
                .as("Имя покемена не должно измениться")
                .isEqualTo("Pikachu");
        assertThat(ash.getPokemon().getType())
                .as("Тип покемона не должен измениться")
                .isEqualTo("Electric");
        assertThat(ash.getPokemon().getLevel())
                .as("Уровень покемона не должен измениться")
                .isEqualTo(1);


    }
    //взлом через геттер
    @Test
    @DisplayName("Геттер должен возвращать новую копию, а не оригинал")
    void shouldReturnCopyFromGetter() {
        Pokemon stolenPokemon = ash.getPokemon();
        stolenPokemon.setName("StolenPikachu");
        stolenPokemon.setType("Water");
        stolenPokemon.setLevel(99);

        assertThat(stolenPokemon)
                .as("Объекты должны быть разными")
                .isNotSameAs(ash.getPokemon());

        assertThat(ash.getPokemon().getName())
                .as("Имя покемена не должно измениться")
                .isEqualTo("Pikachu");
        assertThat(ash.getPokemon().getType())
                .as("Тип покемона не должен измениться")
                .isEqualTo("Electric");
        assertThat(ash.getPokemon().getLevel())
                .as("Уровень покемона не должен измениться")
                .isEqualTo(1);
    }
    // null safety
    @Test
    @DisplayName("Тест должен выбрасывать ошибку если передать null")
    void shouldThrowIllegalArgumentExceptionWhenPokemonIsNull() {
        assertThatThrownBy(
                () -> new ImmutablePokemonMaster("Ash2", null)
        )
                .isInstanceOf(IllegalArgumentException.class);
    }

}
