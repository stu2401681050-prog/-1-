package pu.fmi.modelrent.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pu.fmi.modelrent.model.AiModel;
import pu.fmi.modelrent.model.enums.ModelSize;

import static org.junit.jupiter.api.Assertions.*;

public class ModelRepositoryTest {

    private ModelRepository modelRepository;

    @BeforeEach
    void setUp(){
        modelRepository = new ModelRepository();
    }

    @Test
    void testFoundByNameSuccess(){
        var model = modelRepository.findByName("rodopi-large-1");
        assertNotNull(model);
        assertEquals(ModelSize.LARGE, model.getSize());
    }

    @Test
    void testWhenAllSmallModelsAreFreeReturnsTheFirstOneInTheSystem(){

        var maritsaSmallOne =
            modelRepository.findFreeBySize(ModelSize.SMALL);

        assertEquals("maritsa-small-1", maritsaSmallOne.getName());
        assertEquals(ModelSize.SMALL, maritsaSmallOne.getSize());
    }

    @Test
    void testThatSecondModelIsReturnedWhenFirstOneIsBusy(){
        AiModel maritsaSmallOne =
            modelRepository.findByName("maritsa-small-1");
        maritsaSmallOne.setBusy(true);

        var maritsaSmallTwo =
                modelRepository.findFreeBySize(ModelSize.SMALL);

        assertNotEquals("maritsa-small-1", maritsaSmallTwo.getName());
        assertEquals("maritsa-small-2", maritsaSmallTwo.getName());
    }
    //Задача 3 
    @Test
    void testThatNoSmallModelIsAvailable() {

        // Arrange - намираме двата малки модела
        AiModel firstModel =
                modelRepository.findByName("maritsa-small-1");

        AiModel secondModel =
                modelRepository.findByName("maritsa-small-2");

        // Правим двата модела заети
        firstModel.setBusy(true);
        secondModel.setBusy(true);

        // Act - търсим свободен SMALL модел
        AiModel freeModel =
                modelRepository.findFreeBySize(ModelSize.SMALL);

        // Assert - очакваме null
        assertNull(freeModel);
    }
}  



