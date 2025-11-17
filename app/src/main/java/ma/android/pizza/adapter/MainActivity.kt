package ma.android.pizza.adapter

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.pizza_recipe.R
import ma.android.pizza.adapter.adapter.PizzaAdapter
import ma.android.pizza.adapter.classes.Pizza
import ma.android.pizza.adapter.service.PizzaService


class MainActivity : AppCompatActivity(), AdapterView.OnItemClickListener {
    private lateinit var fs: PizzaService
    private lateinit var liste: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        liste = findViewById<ListView>(R.id.listview)
        fs = PizzaService.instance!!

        fs.create(
            Pizza(
                "BARBECUED CHICKEN PIZZA",
                3,
                R.mipmap.pizza1,
                35,
                "- 2 boneless skinless chicken breast halves (6 ounces each)\n- 1/4 teaspoon pepper\n- 1 cup barbecue sauce, divided\n- 1 tube (13.8 ounces) refrigerated pizza crust\n- 2 teaspoons olive oil\n-2 cups shredded Gouda cheese\n-1 small red onion, halved and thinly sliced\n-1/4 cup minced fresh cilantro",
                "So fast and so easy with refrigerated pizza crust, these saucy, smoky pizzas make quick fans with their hot-off-the-grill, rustic flavor. They're perfect for spur-of-the- moment cookouts and summer dinners on the patio. —Alicia Trevithick, Temecula, California",
                "STEP 1:\n\n Sprinkle chicken with pepper; place on an oiled grill rack over medium heat. Grill, covered, until a thermometer reads 165°, 5-7 minutes per side, basting frequently with 1/2 cup barbecue sauce during the last 4 minutes. Cool slightly. Cut into cubes.\n\nSTEP 2:\n\n Divide dough in half. On a well-greased large sheet of heavy-duty foil, press each portion of dough into a 10x8-in. rectangle; brush lightly with oil. Invert dough onto grill rack; peel off foil. Grill, covered, over medium heat until bottom is lightly browned, 1-2 minutes.\n\nSTEP 3:\n\n Remove from grill. Spread grilled sides with remaining barbecue sauce. Top with cheese, chicken and onion. Grill, covered, until bottom is lightly browned and cheese is melted, 2-3 minutes. Sprinkle with cilantro. Yield: 2 pizzas (4 pieces each)."
            )
        )

        fs.create(
            Pizza(
                "Margherita", 2, R.mipmap.pizza2, 30,
                "Tomate, Mozzarella, Basilic",
                "La classique pizza italienne.",
                "Etape 1: pâte. Etape 2: sauce tomate. Etape 3: mozzarella et basilic."
            )
        )

        fs.create(
            Pizza(
                "Pepperoni", 4, R.mipmap.pizza3, 40,
                "Sauce tomate, Fromage, Pepperoni",
                "Un favori américain.",
                "Etape 1: pâte. Etape 2: sauce. Etape 3: fromage et pepperoni."
            )
        )

        fs.create(
            Pizza(
                "Quatre Saisons", 3, R.mipmap.pizza4, 45,
                "Artichauts, jambon, champignons, olives.",
                "Divisée en quatre sections distinctes.",
                "Etape 1: pâte. Etape 2: sauce. Etape 3: garnir chaque quadrant."
            )
        )

        fs.create(
            Pizza(
                "Végétarienne", 3, R.mipmap.pizza5, 38,
                "Poivrons, oignons, champignons, olives, maïs.",
                "Sain et coloré, plein de légumes frais.",
                "Etape 1: pâte. Etape 2: sauce. Etape 3: ajouter tous les légumes."
            )
        )

        fs.create(
            Pizza(
                "Hawaïenne", 2, R.mipmap.pizza6, 42,
                "Jambon et ananas.",
                "Le classique sucré-salé qui divise.",
                "Etape 1: pâte. Etape 2: sauce. Etape 3: jambon et morceaux d'ananas."
            )
        )

        fs.create(
            Pizza(
                "Fruits de Mer", 5, R.mipmap.pizza7, 55,
                "Crevettes, calamars, moules, sauce tomate.",
                "Pour les amateurs de la mer.",
                "Etape 1: pâte. Etape 2: sauce. Etape 3: fruits de mer pré-cuits."
            )
        )

        fs.create(
            Pizza(
                "Calzone", 3, R.mipmap.pizza8, 40,
                "Pizza pliée, farcie de ricotta, jambon et mozzarella.",
                "Différente et savoureuse.",
                "Etape 1: pâte. Etape 2: garnir une moitié. Etape 3: plier et sceller."
            )
        )

        fs.create(
            Pizza(
                "Kebab", 4, R.mipmap.pizza9, 48,
                "Viande de kebab, oignons, sauce blanche.",
                "Inspiration orientale.",
                "Etape 1: pâte. Etape 2: sauce tomate. Etape 3: viande et oignons. Etape 4: Sauce blanche après cuisson."
            )
        )


        fs.create(
            Pizza(
                "Quatre Fromages", 5, R.mipmap.pizza10, 50,
                "Mozzarella, Gorgonzola, Parmesan, Chèvre.",
                "Un rêve pour les fans de fromage.",
                "Etape 1: pâte. Etape 2: étaler les fromages et cuire."
            )
        )


        val pizzaList = fs.findAll()
        Log.d("Liste", "Nombre de pizzas: " + pizzaList.size)
        liste.adapter = PizzaAdapter(this, pizzaList)

        liste.onItemClickListener = this //ligne à intégrer
    }
    override fun onItemClick(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
        val id = view.findViewById<TextView>(R.id.id)
        val intent = Intent(this, PizzaDetailActivity::class.java)
//intent.putExtra("Description",id.getText());
        intent.putExtra("id", id.text)
        startActivity(intent)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "text/plain"
        intent.putExtra(Intent.EXTRA_SUBJECT, "Check out these cool recipes!!!")
        intent.putExtra(Intent.EXTRA_TEXT, "The apps link's here....")
        startActivity(Intent.createChooser(intent, "Share via"))
        return super.onOptionsItemSelected(item)
    }
}