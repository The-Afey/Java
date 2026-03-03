package task2;

import task2.accessories.Accessory;
import task2.flowers.Flower;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Bouquet {
    private final ArrayList<Flower> flowers; // коллекция должна быть мутабельной для сортировки
    private final List<Accessory> accessories;
    Bouquet(ArrayList<Flower> flowers, List<Accessory> accessories) {
        this.flowers = flowers;
        this.accessories = accessories;
    }

    public float getPrice(){
        float totalPrice = 0;
        for(Flower flower : flowers)
            totalPrice += flower.getPrice();
        for(Accessory accessory : accessories)
            totalPrice += accessory.getPrice();
        return totalPrice;
    }

    public void sortByFreshness(){
//        flowers.sort(((o1, o2) -> o1.getPluckDate().compareTo(o2.getPluckDate())));
        flowers.sort(Comparator.comparing(Flower::getPluckDate).reversed());
    }

    public Optional<Flower> findByStemLength(float minStemLength,
                                             float maxStemLength){
        for(Flower flower : flowers)
            if(flower.getStemLength() > minStemLength && flower.getStemLength() < maxStemLength)
                return Optional.of(flower);
        return Optional.empty();
    }

    @Override
    public String toString() {
        var sb = new StringBuilder();
        sb.append("Цветы:\n");
        for (Flower flower : flowers)
            sb.append(flower.toString()).append("\n");
        sb.append("Аксессуары:\n");
        for (Accessory accessory : accessories)
            sb.append(accessory.toString()).append("\n");
        return sb.toString();
    }
}
