package lab09;

import java.util.*;

public class PetHotel {
    List<Pet> petList = new ArrayList<>();

    public void checkIn(Pet pet){
        petList.add(pet);
    }

    public void checkOut(Pet pet){
        petList.removeIf(x -> petList.contains(x));
    }

    public int nrPets() {
        return petList.size();
    }
}
