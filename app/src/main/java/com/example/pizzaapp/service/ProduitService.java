package com.example.pizzaapp.service;

import com.example.pizzaapp.R;
import com.example.pizzaapp.classes.Produit;
import com.example.pizzaapp.dao.IDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    private static ProduitService INSTANCE;
    private final List<Produit> data = new ArrayList<>();

    private ProduitService() {
        seed();
    }

    public static synchronized ProduitService getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ProduitService();
        }
        return INSTANCE;
    }

    private void seed() {
        // Pizza 1 : Poulet Barbecue
        data.add(new Produit("DELICE POULET BBQ", 75.0, R.mipmap.pizza_1, "35 min",
                "• Blancs de poulet grillés\n• Sauce barbecue fumée\n• Fromage Gouda fondu\n• Oignons rouges et coriandre fraîche",
                "Une pizza savoureuse qui combine le goût fumé du gril avec la tendresse du poulet. Une recette rapide et gourmande pour les amateurs de saveurs américaines.",
                "1. Griller le poulet assaisonné et le couper en dés.\n2. Étaler la sauce BBQ sur la pâte.\n3. Ajouter le fromage, le poulet et les oignons avant de faire dorer au four."));

        // Pizza 2 : Bruschetta
        data.add(new Produit("BRUSCHETTA ITALIENNE", 59.0, R.mipmap.pizza_2, "35 min",
                "• Saucisse italienne légère\n• Pepperoni de dinde\n• Tomates fraîches concassées\n• Basilic frais et ail émincé\n• Filet d'huile d'olive et vinaigre balsamique",
                "Le mélange parfait entre une pizza classique et la fraîcheur d'une bruschetta romaine. Riche en herbes aromatiques et en tomates juteuses.",
                "1. Cuire la saucisse à la poêle.\n2. Garnir la pâte de pepperoni et de fromage, puis enfourner.\n3. Ajouter le mélange frais (tomates, basilic, ail) juste avant de servir."));

        // Pizza 3 : Épinards
        data.add(new Produit("DOUCEUR AUX ÉPINARDS", 49.0, R.mipmap.pizza_3, "25 min",
                "• Sauce Alfredo onctueuse\n• Épinards frais hachés\n• Tomates cerises\n• Mélange de fromages italiens",
                "Une option végétarienne crémeuse qui fait aimer les légumes à toute la famille. Simple, rapide et très nutritive.",
                "1. Napper la pâte de sauce blanche Alfredo.\n2. Répartir généreusement les épinards et les tranches de tomates.\n3. Cuire jusqu'à ce que les bords soient bien dorés."));

        // Pizza 4 : Deep-Dish Sausage
        data.add(new Produit("DEEP-DISH TRADITION", 89.0, R.mipmap.pizza_4, "45 min",
                "• Pâte épaisse maison\n• Saucisse paysanne\n• Sauce tomate aux herbes (origan, basilic)\n• Double dose de mozzarella",
                "Inspirée de la célèbre pizza de Chicago, cette version épaisse est généreusement garnie de fromage filant et d'herbes du jardin.",
                "1. Préparer une pâte levée et l'étaler dans un moule profond.\n2. Superposer les couches de fromage, de viande et de légumes sautés.\n3. Cuire à feu moyen pour une croûte croustillante et un cœur fondant."));

        // Pizza 5 : Classique Maison
        data.add(new Produit("LA SPÉCIALE MAISON", 49.0, R.mipmap.pizza_5, "50 min",
                "• Bœuf haché assaisonné\n• Poivrons verts croquants\n• Sauce tomate basilic\n• Mozzarella râpée",
                "La pizza réconfortante par excellence. Une recette équilibrée avec une pâte dorée et une garniture généreuse.",
                "1. Faire revenir le bœuf avec des oignons.\n2. Étaler la sauce tomate parfumée sur la pâte levée.\n3. Garnir et cuire à 200°C pendant 25 minutes."));

        // Pizza 6 : Pesto Chicken
        data.add(new Produit("POULET AU PESTO", 39.0, R.mipmap.pizza_6, "50 min",
                "• Pesto de basilic frais\n• Émincé de poulet\n• Champignons de Paris\n• Trio de poivrons (rouge, jaune, vert)",
                "Une explosion de saveurs méditerranéennes. Le pesto apporte une touche d'élégance à ce mélange de poulet et de légumes.",
                "1. Préparer la pâte au levain.\n2. Saisir le poulet et les légumes à la poêle.\n3. Napper de pesto, ajouter la garniture et cuire jusqu'au brunissement du fromage."));

        // Pizza 7 : Mexican Style
        data.add(new Produit("MEXICAINE ÉPICÉE", 49.0, R.mipmap.pizza_7, "30 min",
                "• Purée de haricots noirs\n• Piments jalapeños\n• Cheddar et Pepper Jack\n• Épinards et coriandre",
                "Une pizza originale aux accents mexicains. Relevée juste ce qu'il faut pour réveiller vos papilles.",
                "1. Tartiner la base avec les haricots écrasés et épicés.\n2. Ajouter les tomates, les piments et le mélange de fromages.\n3. Enfourner 12 minutes pour un résultat croustillant."));

        // Pizza 8 : Bacon Cheeseburger
        data.add(new Produit("BACON CHEESEBURGER", 79.0, R.mipmap.pizza_8, "20 min",
                "• Bœuf grillé et bacon croustillant\n• Cornichons façon pickles\n• Cheddar fondu\n• Épices italiennes",
                "Le meilleur des deux mondes : le goût d'un burger juteux sur une pâte à pizza croustillante. Un succès garanti auprès des enfants.",
                "1. Cuire la viande hachée.\n2. Garnir la base avec la sauce, la viande, le bacon et les cornichons.\n3. Couvrir de cheddar et gratiner au four."));

        // Pizza 9 : Margherita Royale
        data.add(new Produit("MARGHERITA AUTHENTIQUE", 55.0, R.mipmap.pizza_5, "30 min",
                "• Sauce tomate artisanale\n• Mozzarella di bufala\n• Feuilles de basilic frais\n• Huile d'olive extra vierge",
                "L'emblème de l'Italie. Trois ingrédients de qualité pour représenter les couleurs du drapeau italien. La simplicité absolue.",
                "1. Étaler finement la pâte à la main.\n2. Disposer la tomate et les tranches de mozzarella.\n3. Ajouter le basilic frais après la cuisson pour préserver son parfum."));

        // Pizza 10 : Stuffed Pepperoni
        data.add(new Produit("L'EXTRA STUFFED", 49.0, R.mipmap.pizza_10, "45 min",
                "• Double pâte (dessus-dessous)\n• Pepperoni et saucisse italienne\n• Champignons et épices\n• Cœur fondant au fromage",
                "Une pizza farcie pour les grandes faims. Tout le goût est enfermé entre deux couches de pâte dorée.",
                "1. Tapisser le moule de pâte et remplir de fromage et de charcuterie.\n2. Recouvrir avec la deuxième couche de pâte et sceller les bords.\n3. Cuire longuement pour que l'intérieur soit parfaitement chaud."));
    }

    @Override
    public Produit create(Produit p) {
        data.add(p);
        return p;
    }

    @Override
    public Produit update(Produit p) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == p.getId()) {
                data.set(i, p);
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id) {
        return data.removeIf(x -> x.getId() == id);
    }

    @Override
    public Produit findById(long id) {
        for (Produit p : data) if (p.getId() == id) return p;
        return null;
    }

    @Override
    public List<Produit> findAll() {
        return Collections.unmodifiableList(data);
    }
}