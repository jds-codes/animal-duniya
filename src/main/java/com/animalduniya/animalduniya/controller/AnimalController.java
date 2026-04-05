package com.animalduniya.animalduniya.controller;

import com.animalduniya.animalduniya.model.Animal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AnimalController {

    private List<Animal> getAnimalData() {
        List<Animal> animals = new ArrayList<>();
        
        // ১ থেকে ২২টি প্রাণীর ডাটা নিচে দেয়া হলো
        animals.add(new Animal(1, "Royal Bengal Tiger", "Panthera tigris", "The national animal of Bangladesh and India, known for its strength and majestic stripes.", "Sundarbans and Tropical Forests", "/images/tiger.jpg"));
        animals.add(new Animal(2, "African Elephant", "Loxodonta", "The largest land animal on Earth, famous for its long trunk and ivory tusks.", "African Savannah and Forests", "/images/elephant.jpg"));
        animals.add(new Animal(3, "African Lion", "Panthera leo", "Known as the 'King of the Jungle', lions are famous for their loud roars and social prides.", "Grasslands and Savannahs", "/images/lion.jpg"));
        animals.add(new Animal(4, "Giant Panda", "Ailuropoda melanoleuca", "Cute black and white bears that spend most of their day eating bamboo.", "Mountains of Central China", "/images/panda.jpg"));
        animals.add(new Animal(5, "Giraffe", "Giraffa camelopardalis", "The tallest living terrestrial animal, characterized by its extremely long neck and legs.", "African Savannahs", "/images/giraffe.jpg"));
        animals.add(new Animal(6, "Zebra", "Equus quagga", "Well-known for its distinctive black and white striped coat, unique to every individual.", "African Plains and Woodlands", "/images/zebra.jpg"));
        animals.add(new Animal(7, "Red Kangaroo", "Macropodidae", "The largest marsupial, known for their powerful hind legs used for hopping and boxing.", "Australian Outback", "/images/kangaroo.jpg"));
        animals.add(new Animal(8, "Koala", "Phascolarctos cinereus", "Slow-moving tree-dwellers that eat eucalyptus leaves and carry babies in pouches.", "Eucalyptus Forests of Australia", "/images/koala.jpg"));
        animals.add(new Animal(9, "Mountain Gorilla", "Gorilla beringei", "Highly intelligent primates that live in tight-knit family groups in mountain forests.", "Tropical Rainforests of Africa", "/images/gorilla.jpg"));
        animals.add(new Animal(10, "Cheetah", "Acinonyx jubatus", "The fastest land animal, capable of reaching speeds up to 120 km/h in short bursts.", "Open Plains and Savannahs", "/images/cheetah.jpg"));
        animals.add(new Animal(11, "Rhinoceros", "Rhinocerotidae", "Thick-skinned herbivores known for their large horns made of keratin.", "Grasslands and Forests", "/images/rhino.jpg"));
        animals.add(new Animal(12, "Hippopotamus", "Hippopotamus amphibius", "Large, semi-aquatic mammals that spend their days submerged in water to keep cool.", "Rivers and Lakes of Africa", "/images/hippo.jpg"));
        animals.add(new Animal(13, "Gray Wolf", "Canis lupus", "Intelligent pack hunters that communicate through howling and complex body language.", "Forests and Tundra of Northern Hemisphere", "/images/wolf.jpg"));
        animals.add(new Animal(14, "Red Fox", "Vulpes vulpes", "Known for being clever and adaptable, with a beautiful bushy red tail.", "Forests and Urban areas globally", "/images/fox.jpg"));
        animals.add(new Animal(15, "Polar Bear", "Ursus maritimus", "The world's largest land carnivore, perfectly adapted to live in freezing arctic conditions.", "Arctic Ice Caps", "/images/polar-bear.jpg"));
        animals.add(new Animal(16, "Emperor Penguin", "Aptenodytes forsteri", "Flightless birds that survive the harsh Antarctic winters in large huddles.", "Antarctica Ice and Oceans", "/images/penguin.jpg"));
        animals.add(new Animal(17, "Nile Crocodile", "Crocodylus niloticus", "One of the most dangerous predators in the world, living in fresh and saltwater.", "Rivers and Swamps of Africa", "/images/crocodile.jpg"));
        animals.add(new Animal(18, "King Cobra", "Ophiophagus hannah", "The world's longest venomous snake, famous for its hood and deadly strike.", "Rainforests of South and Southeast Asia", "/images/cobra.jpg"));
        animals.add(new Animal(19, "Golden Eagle", "Aquila chrysaetos", "A powerful bird of prey with incredible eyesight and sharp talons for hunting.", "Mountains and Cliffs", "/images/eagle.jpg"));
        animals.add(new Animal(20, "Snowy Owl", "Bubo scandiacus", "Large white owls that hunt during the day and are famously adapted to the cold.", "Arctic Tundra", "/images/owl.jpg"));
        animals.add(new Animal(21, "Bottlenose Dolphin", "Tursiops", "Highly intelligent marine mammals known for their friendly behavior and jumping.", "Oceans and Coastal Waters", "/images/dolphin.jpg"));
        animals.add(new Animal(22, "Great White Shark", "Carcharodon carcharias", "The world's largest known predatory fish, a top-level predator of the oceans.", "Coastal and Deep Oceans", "/images/shark.jpg"));

        return animals;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/explore")
    public String explore(Model model) {
        model.addAttribute("animals", getAnimalData());
        return "explore";
    }

    @GetMapping("/animal/{id}")
    public String details(@PathVariable int id, Model model) {
        Animal animal = getAnimalData().stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("animal", animal);
        return "detail";
    }
}