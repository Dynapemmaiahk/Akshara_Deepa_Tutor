// FILE: app/src/main/java/com/aksharadeeptutor/data/db/SeedData.kt
// PURPOSE: Seed subjects, chapters, and 120 offline SSLC-aligned MCQs.
package com.aksharadeeptutor.data.db

import com.aksharadeeptutor.data.entity.Chapter
import com.aksharadeeptutor.data.entity.Question
import com.aksharadeeptutor.data.entity.Subject

object SeedData {
    suspend fun seedDatabase(database: AppDatabase) {
        val subjectIds = database.subjectDao().insertAll(
            listOf(
                Subject(name = "Science", iconRes = "ic_book"),
                Subject(name = "Mathematics", iconRes = "ic_book"),
                Subject(name = "Social Studies", iconRes = "ic_book")
            )
        )

        val chapterPairs = buildChapters(subjectIds)
        val chapterIds = database.chapterDao().insertAll(chapterPairs.map { it.second })
        val titleToId = chapterPairs.mapIndexed { index, pair -> pair.first to chapterIds[index] }.toMap()
        database.questionDao().insertAll(buildQuestions(titleToId))
    }

    private fun buildChapters(subjectIds: List<Long>): List<Pair<String, Chapter>> {
        val science = listOf(
            "Chemical Reactions and Equations", "Acids Bases and Salts", "Metals and Non-Metals",
            "Carbon and its Compounds", "Periodic Classification of Elements", "Life Processes",
            "Control and Coordination", "Light Reflection and Refraction"
        )
        val mathematics = listOf(
            "Real Numbers", "Polynomials", "Pair of Linear Equations", "Quadratic Equations",
            "Arithmetic Progressions", "Triangles", "Coordinate Geometry", "Introduction to Trigonometry"
        )
        val social = listOf(
            "Nationalism in India", "The Rise of Nazism", "Agriculture in India",
            "Minerals and Energy Resources", "Manufacturing Industries", "Forest and Wildlife Resources",
            "Political Parties", "Outcomes of Democracy"
        )
        return listOf(science to subjectIds[0], mathematics to subjectIds[1], social to subjectIds[2])
            .flatMap { (titles, subjectId) -> titles.map { title -> title to Chapter(subjectId = subjectId, title = title) } }
    }

    private fun q(chapterId: Long, text: String, a: String, b: String, c: String, d: String, correct: String, explanation: String): Question {
        return Question(chapterId = chapterId, questionText = text, optionA = a, optionB = b, optionC = c, optionD = d, correctOption = correct, explanation = explanation)
    }

    private fun buildQuestions(ids: Map<String, Long>): List<Question> {
        val data = linkedMapOf<String, List<List<String>>>(
            "Chemical Reactions and Equations" to listOf(
                listOf("Which gas is released when zinc reacts with dilute sulphuric acid?", "Oxygen", "Hydrogen", "Nitrogen", "Carbon dioxide", "B", "Zinc displaces hydrogen from dilute acid, forming zinc sulphate and hydrogen gas."),
                listOf("A reaction in which heat is released is called", "Endothermic", "Combination", "Exothermic", "Displacement", "C", "Exothermic reactions release heat to the surroundings."),
                listOf("The brown coating formed on iron in moist air is mainly", "Aluminium oxide", "Hydrated iron oxide", "Copper carbonate", "Calcium oxide", "B", "Rust is hydrated iron(III) oxide formed by oxidation of iron in air and moisture."),
                listOf("In a balanced chemical equation, the number of atoms of each element is", "Changed", "Equal on both sides", "Zero", "Shown only for products", "B", "Balancing follows conservation of mass."),
                listOf("Heating calcium carbonate gives calcium oxide and carbon dioxide. This is a", "Decomposition reaction", "Neutralisation reaction", "Double displacement reaction", "Precipitation reaction", "A", "One compound breaks into simpler products on heating.")
            ),
            "Acids Bases and Salts" to listOf(
                listOf("An acid turns blue litmus", "Green", "Red", "Yellow", "Colourless", "B", "Acids turn blue litmus red."),
                listOf("The pH of a neutral solution at 25 C is", "0", "7", "10", "14", "B", "Pure water is neutral and has pH 7 at 25 C."),
                listOf("Baking soda is chemically", "Sodium carbonate", "Sodium hydrogen carbonate", "Calcium carbonate", "Sodium chloride", "B", "Baking soda is NaHCO3."),
                listOf("Acid plus base gives salt and water. This reaction is", "Oxidation", "Neutralisation", "Reduction", "Fermentation", "B", "Neutralisation forms salt and water."),
                listOf("Which acid is present in vinegar?", "Citric acid", "Acetic acid", "Lactic acid", "Tartaric acid", "B", "Vinegar contains dilute acetic acid.")
            ),
            "Metals and Non-Metals" to listOf(
                listOf("Which metal is liquid at room temperature?", "Iron", "Mercury", "Aluminium", "Sodium", "B", "Mercury is the common metal liquid at room temperature."),
                listOf("Metals generally form", "Negative ions", "Positive ions", "Covalent gases", "No ions", "B", "Metals lose electrons and form cations."),
                listOf("Which non-metal is a good conductor of electricity?", "Sulphur", "Phosphorus", "Graphite", "Iodine", "C", "Graphite conducts electricity due to delocalised electrons."),
                listOf("The process of coating iron with zinc is", "Alloying", "Galvanisation", "Roasting", "Calcination", "B", "Galvanisation protects iron from rusting."),
                listOf("Most reactive metals are extracted by", "Electrolysis", "Simple heating", "Hand picking", "Sedimentation", "A", "Highly reactive metals need electrolytic reduction.")
            ),
            "Carbon and its Compounds" to listOf(
                listOf("Carbon forms many compounds mainly because of", "High density", "Catenation and tetravalency", "Metallic nature", "Radioactivity", "B", "Carbon is tetravalent and bonds with itself to form chains."),
                listOf("The functional group in alcohols is", "-COOH", "-CHO", "-OH", "-CO-", "C", "Alcohols contain the hydroxyl group."),
                listOf("Methane has the formula", "CH4", "C2H6", "C2H4", "C3H8", "A", "Methane is the simplest alkane with one carbon and four hydrogens."),
                listOf("Soaps are sodium or potassium salts of", "Mineral acids", "Fatty acids", "Strong bases", "Alcohols", "B", "Soap molecules are salts of long-chain fatty acids."),
                listOf("Ethanoic acid is commonly called", "Formic acid", "Acetic acid", "Citric acid", "Oxalic acid", "B", "Ethanoic acid is the IUPAC name of acetic acid.")
            ),
            "Periodic Classification of Elements" to listOf(
                listOf("Modern periodic table is arranged by increasing", "Atomic mass", "Atomic number", "Density", "Valency only", "B", "Modern classification is based on atomic number."),
                listOf("Elements in the same group have similar", "Atomic sizes only", "Chemical properties", "Mass numbers", "Physical state", "B", "Same group elements have the same valence electron pattern."),
                listOf("Across a period, atomic size generally", "Increases", "Decreases", "Remains same", "Becomes zero", "B", "Effective nuclear charge increases across a period."),
                listOf("Mendeleev left gaps for", "Unknown elements", "Noble gases only", "Isotopes", "Mixtures", "A", "He predicted properties of elements not yet discovered."),
                listOf("Noble gases are placed in", "Group 1", "Group 2", "Group 17", "Group 18", "D", "Group 18 elements have full outer shells.")
            ),
            "Life Processes" to listOf(
                listOf("The site of photosynthesis in plants is", "Mitochondria", "Chloroplast", "Ribosome", "Nucleus", "B", "Chlorophyll in chloroplasts traps light for photosynthesis."),
                listOf("The enzyme in saliva that digests starch is", "Pepsin", "Trypsin", "Amylase", "Lipase", "C", "Salivary amylase begins starch digestion."),
                listOf("Human blood is pumped by the", "Lungs", "Heart", "Kidney", "Liver", "B", "The heart is the muscular pumping organ."),
                listOf("The functional unit of kidney is", "Neuron", "Nephron", "Alveolus", "Villus", "B", "Nephrons filter blood and form urine."),
                listOf("Exchange of gases in lungs occurs in", "Bronchi", "Alveoli", "Trachea", "Diaphragm", "B", "Alveoli provide large surface area for gas exchange.")
            ),
            "Control and Coordination" to listOf(
                listOf("The basic unit of the nervous system is", "Nephron", "Neuron", "Hormone", "Alveolus", "B", "Neurons transmit nerve impulses."),
                listOf("A reflex action is controlled mainly by", "Spinal cord", "Stomach", "Kidney", "Pancreas", "A", "Reflex arcs pass through the spinal cord for quick response."),
                listOf("The plant hormone responsible for bending towards light is", "Auxin", "Insulin", "Thyroxine", "Adrenaline", "A", "Auxin redistribution causes phototropic bending."),
                listOf("Insulin is secreted by", "Thyroid", "Pancreas", "Adrenal gland", "Pituitary", "B", "Pancreatic beta cells secrete insulin."),
                listOf("The brain part for balance and posture is", "Cerebrum", "Cerebellum", "Medulla", "Hypothalamus", "B", "Cerebellum coordinates movement and balance.")
            ),
            "Light Reflection and Refraction" to listOf(
                listOf("The angle of incidence is equal to the angle of", "Refraction", "Reflection", "Dispersion", "Deviation", "B", "This is the law of reflection."),
                listOf("A concave mirror can form a real image when the object is", "Beyond focus", "At pole only", "Behind mirror", "At infinity only", "A", "Objects beyond focus of a concave mirror form real images."),
                listOf("Lens power is measured in", "Watt", "Joule", "Dioptre", "Newton", "C", "Power of a lens is measured in dioptres."),
                listOf("The refractive index of a medium is related to", "Speed of light in the medium", "Mass of object", "Temperature only", "Area of lens", "A", "Refractive index compares light speed in vacuum and medium."),
                listOf("A convex lens is also called", "Diverging lens", "Converging lens", "Plane lens", "Opaque lens", "B", "Convex lenses converge parallel rays.")
            ),
            "Real Numbers" to listOf(
                listOf("Euclid's division lemma states a = bq + r where r is", "Less than 0", "Greater than b", "0 <= r < b", "Equal to q", "C", "The remainder must be non-negative and smaller than the divisor."),
                listOf("The HCF of 12 and 18 is", "3", "6", "12", "18", "B", "6 is the greatest number dividing both 12 and 18."),
                listOf("The decimal expansion of 1/8 is", "Terminating", "Non-terminating repeating", "Non-repeating", "Undefined", "A", "1/8 = 0.125 terminates."),
                listOf("Every composite number can be expressed as a product of", "Odd numbers only", "Prime numbers", "Fractions", "Irrational numbers", "B", "This is the fundamental theorem of arithmetic."),
                listOf("The LCM of 4 and 6 is", "2", "10", "12", "24", "C", "12 is the smallest common multiple.")
            ),
            "Polynomials" to listOf(
                listOf("The degree of 3x^2 + 2x + 1 is", "1", "2", "3", "0", "B", "Degree is the highest exponent of x."),
                listOf("If p(1)=0, then x-1 is a", "Coefficient", "Factor", "Constant", "Remainder", "B", "By factor theorem, x-a is a factor if p(a)=0."),
                listOf("A quadratic polynomial has at most", "One zero", "Two zeroes", "Three zeroes", "No terms", "B", "Degree two polynomials have at most two zeroes."),
                listOf("For ax^2+bx+c, sum of zeroes is", "c/a", "-b/a", "b/c", "-c/b", "B", "The sum of zeroes of a quadratic is -b/a."),
                listOf("The remainder when p(x) is divided by x-a is", "p(a)", "p(0)", "a", "0 always", "A", "This is the remainder theorem.")
            ),
            "Pair of Linear Equations" to listOf(
                listOf("Two linear equations in two variables represent", "Circles", "Lines", "Parabolas", "Points only", "B", "Each linear equation graphs as a straight line."),
                listOf("If two lines intersect at one point, the pair has", "No solution", "Unique solution", "Infinite solutions", "Two solutions", "B", "The intersection point is the unique solution."),
                listOf("The equation x + y = 5 is", "Linear", "Quadratic", "Cubic", "Exponential", "A", "Variables have first power only."),
                listOf("Parallel distinct lines have", "Unique solution", "No solution", "Infinite solutions", "Three solutions", "B", "Parallel distinct lines never intersect."),
                listOf("Coincident lines have", "No solution", "Unique solution", "Infinite solutions", "Negative solution only", "C", "Every point on the line satisfies both equations.")
            ),
            "Quadratic Equations" to listOf(
                listOf("A quadratic equation has degree", "1", "2", "3", "4", "B", "Quadratic equations have highest power 2."),
                listOf("The discriminant of ax^2+bx+c=0 is", "b^2-4ac", "a^2-4bc", "c^2-4ab", "2ab", "A", "The discriminant is b squared minus 4ac."),
                listOf("If discriminant is zero, roots are", "Real and equal", "Imaginary only", "Always negative", "No roots", "A", "D=0 gives equal real roots."),
                listOf("The product of roots of ax^2+bx+c=0 is", "-b/a", "c/a", "a/c", "b/c", "B", "Product of roots equals c/a."),
                listOf("x^2 - 9 = 0 has roots", "0 and 9", "3 and -3", "9 and -9", "1 and 9", "B", "x squared equals 9, so x is plus or minus 3.")
            ),
            "Arithmetic Progressions" to listOf(
                listOf("In an AP, the difference between consecutive terms is", "Variable", "Common difference", "Product", "Ratio", "B", "An AP has a fixed common difference."),
                listOf("The nth term of an AP is", "a+(n-1)d", "a+nd", "adn", "n/a", "A", "The standard formula is a plus n minus 1 times d."),
                listOf("For AP 2, 5, 8, the common difference is", "2", "3", "5", "8", "B", "Each term increases by 3."),
                listOf("If d=0, all terms of the AP are", "Increasing", "Decreasing", "Equal", "Undefined", "C", "Zero common difference means every term is the same."),
                listOf("The sum of first n terms of AP is", "n/2[2a+(n-1)d]", "a+(n-1)d", "nd only", "a/d", "A", "This is the standard AP sum formula.")
            ),
            "Triangles" to listOf(
                listOf("Similar triangles have corresponding angles", "Unequal", "Equal", "Right only", "Obtuse only", "B", "Equal corresponding angles are required for similarity."),
                listOf("Pythagoras theorem applies to", "Right triangles", "All quadrilaterals", "Circles", "Only equilateral triangles", "A", "It relates sides of a right triangle."),
                listOf("If two triangles are equiangular, they are", "Always congruent", "Similar", "Scalene only", "Impossible", "B", "AAA criterion proves similarity."),
                listOf("The longest side of a right triangle is the", "Altitude", "Median", "Hypotenuse", "Base always", "C", "The hypotenuse is opposite the right angle."),
                listOf("Basic proportionality theorem is also called", "Thales theorem", "Euclid lemma", "Remainder theorem", "Angle sum theorem", "A", "A line parallel to one side divides the other sides proportionally.")
            ),
            "Coordinate Geometry" to listOf(
                listOf("The distance between (0,0) and (3,4) is", "5", "7", "12", "1", "A", "Using distance formula gives square root of 9 plus 16."),
                listOf("The midpoint of (2,4) and (6,8) is", "(4,6)", "(8,12)", "(2,2)", "(6,4)", "A", "Average x-coordinates and y-coordinates."),
                listOf("The x-axis has y-coordinate", "1", "0", "-1", "Any fixed value 2", "B", "Every point on x-axis has y=0."),
                listOf("The origin is", "(1,1)", "(0,0)", "(0,1)", "(1,0)", "B", "The axes meet at (0,0)."),
                listOf("The section formula divides a segment in a given", "Ratio", "Angle", "Area", "Volume", "A", "Section formula finds coordinates of a point dividing a line segment in a ratio.")
            ),
            "Introduction to Trigonometry" to listOf(
                listOf("sin theta in a right triangle equals", "Opposite/Hypotenuse", "Adjacent/Hypotenuse", "Opposite/Adjacent", "Hypotenuse/Opposite", "A", "Sine is opposite side over hypotenuse."),
                listOf("cos 0 degree equals", "0", "1", "1/2", "Undefined", "B", "cos 0 degree is 1."),
                listOf("tan theta equals", "sin theta/cos theta", "cos theta/sin theta", "1/sin theta", "1/cos theta", "A", "Tangent is the ratio of sine to cosine."),
                listOf("sec theta is reciprocal of", "sin theta", "cos theta", "tan theta", "cot theta", "B", "Secant is 1 over cosine."),
                listOf("sin 30 degree equals", "1", "0", "1/2", "sqrt(3)/2", "C", "The standard value of sin 30 degree is 1/2.")
            ),
            "Nationalism in India" to listOf(
                listOf("The Non-Cooperation Movement was launched by", "Mahatma Gandhi", "Subhas Chandra Bose", "B. R. Ambedkar", "Bal Gangadhar Tilak", "A", "Gandhi launched it after Rowlatt Act and Khilafat concerns."),
                listOf("The Salt March began from", "Sabarmati Ashram", "Delhi", "Mumbai", "Kolkata", "A", "Gandhi started the Dandi March from Sabarmati Ashram."),
                listOf("The Jallianwala Bagh massacre happened in", "1917", "1919", "1922", "1930", "B", "The massacre occurred on 13 April 1919."),
                listOf("Swaraj means", "Foreign rule", "Self-rule", "Tax collection", "Industrialisation", "B", "Swaraj means self-rule."),
                listOf("Civil Disobedience Movement was linked with breaking the", "Salt law", "Forest only", "Railway law", "Factory law", "A", "Gandhi chose salt as a symbol of unjust colonial rule.")
            ),
            "The Rise of Nazism" to listOf(
                listOf("Nazi Party rose to power in", "Germany", "France", "Britain", "Italy", "A", "Nazism was a German political movement."),
                listOf("Adolf Hitler became Chancellor of Germany in", "1919", "1929", "1933", "1945", "C", "Hitler was appointed Chancellor in January 1933."),
                listOf("The Treaty of Versailles was signed after", "World War I", "World War II", "Cold War", "French Revolution", "A", "Germany faced harsh terms after World War I."),
                listOf("The Nazi secret police was called", "Gestapo", "Duma", "Diet", "SSLC", "A", "Gestapo was the secret state police."),
                listOf("Nazi ideology promoted", "Democratic equality", "Racial hierarchy", "Religious tolerance", "Non-violence", "B", "Nazism promoted racist ideas of Aryan superiority.")
            ),
            "Agriculture in India" to listOf(
                listOf("Kharif crops are usually sown with the", "Monsoon", "Winter frost", "Summer dust", "Autumn snow", "A", "Kharif season depends on monsoon rains."),
                listOf("Rice grows best in", "High rainfall areas", "Deserts only", "Cold tundra", "Dry plateaus only", "A", "Paddy needs warm climate and plenty of water."),
                listOf("Rabi crops include", "Wheat", "Jute", "Paddy", "Cotton only", "A", "Wheat is a major rabi crop."),
                listOf("Plantation crop among these is", "Tea", "Wheat", "Gram", "Mustard", "A", "Tea is grown on plantations."),
                listOf("Green Revolution increased production of", "Food grains", "Coal", "Steel", "Textiles", "A", "It used HYV seeds, irrigation, and fertilisers to raise food grain output.")
            ),
            "Minerals and Energy Resources" to listOf(
                listOf("Coal is a", "Conventional energy resource", "Non-metallic mineral only", "Solar resource", "Forest product", "A", "Coal is a conventional fossil fuel."),
                listOf("Bauxite is the ore of", "Iron", "Aluminium", "Copper", "Gold", "B", "Aluminium is extracted from bauxite."),
                listOf("Petroleum is called black gold because it is", "Valuable", "Always solid", "Edible", "Magnetic", "A", "Petroleum is economically very valuable."),
                listOf("Solar energy is", "Renewable", "Exhaustible fossil fuel", "Metallic mineral", "Radioactive waste", "A", "Sunlight is a renewable source of energy."),
                listOf("Iron ore is mainly used in", "Steel industry", "Paper industry", "Silk weaving", "Tea estates", "A", "Iron ore is the basic raw material for steel.")
            ),
            "Manufacturing Industries" to listOf(
                listOf("Manufacturing means", "Converting raw materials into useful goods", "Only farming", "Only mining", "Only fishing", "A", "Manufacturing adds value by processing raw materials."),
                listOf("Cotton textile industry uses", "Cotton fibre", "Bauxite", "Coal tar only", "Iron ore", "A", "Cotton fibre is spun and woven into textiles."),
                listOf("The iron and steel industry is a", "Basic industry", "Only consumer industry", "Cottage craft only", "Service activity only", "A", "It supplies material to many other industries."),
                listOf("Industrial pollution can be reduced by", "Effluent treatment", "Dumping into rivers", "More smoke", "Ignoring waste", "A", "Treatment plants reduce harmful discharge."),
                listOf("Agro-based industries depend on", "Agricultural raw materials", "Only minerals", "Only forests", "Only imported oil", "A", "They process products such as cotton, sugarcane, and jute.")
            ),
            "Forest and Wildlife Resources" to listOf(
                listOf("Biodiversity means variety of", "Living organisms", "Rocks only", "Buildings", "Vehicles", "A", "Biodiversity includes plants, animals, and microorganisms."),
                listOf("Reserved forests are generally", "Highly protected", "Unprotected", "Only private gardens", "Open for mining always", "A", "Reserved forests receive the highest legal protection among forest classes."),
                listOf("Chipko Movement is associated with protecting", "Forests", "Coal mines", "Factories", "Roads", "A", "Chipko involved hugging trees to prevent felling."),
                listOf("Deforestation can cause", "Soil erosion", "More biodiversity always", "More rainfall always", "No impact", "A", "Tree removal exposes soil to erosion."),
                listOf("Wildlife sanctuaries protect", "Animals and habitats", "Only factories", "Only cities", "Only railways", "A", "Sanctuaries conserve wildlife and habitats.")
            ),
            "Political Parties" to listOf(
                listOf("A political party is a group that seeks to", "Contest elections and form government", "Avoid public policy", "Run only schools", "Ban voting", "A", "Parties organize candidates, policies, and governments."),
                listOf("India has a", "Multi-party system", "One-party system only", "No party system", "Military party system", "A", "Many national and regional parties contest elections in India."),
                listOf("An opposition party", "Questions the ruling party", "Cannot speak", "Runs courts", "Appoints all voters", "A", "Opposition checks and criticises government policies."),
                listOf("A party manifesto contains", "Election promises and policies", "Only sports results", "Weather reports", "Personal diaries", "A", "Manifestos state party programmes for voters."),
                listOf("Recognised parties get", "Reserved election symbols", "No rights", "Automatic victory", "No candidates", "A", "Election Commission grants symbols to recognised parties.")
            ),
            "Outcomes of Democracy" to listOf(
                listOf("Democracy is expected to produce", "Accountable government", "Rule by one family only", "No elections", "No rights", "A", "Democratic governments are answerable to citizens."),
                listOf("A key feature of democracy is", "Regular free and fair elections", "No debate", "Secret monarchy", "Military rule", "A", "Elections let people choose and change governments."),
                listOf("Democracy handles social differences through", "Dialogue and accommodation", "Force only", "Censorship only", "No representation", "A", "Democratic politics allows negotiation among groups."),
                listOf("Transparency means citizens can", "Know decision-making processes", "Never question", "Avoid laws", "Cancel courts", "A", "Transparency makes governance open to public scrutiny."),
                listOf("Democracy may be slow because it requires", "Deliberation and consultation", "No rules", "No voting", "Only one person's order", "A", "Consultation can take time but improves legitimacy.")
            )
        )

        return data.flatMap { (title, rows) ->
            val chapterId = requireNotNull(ids[title]) { "Missing chapter id for $title" }
            rows.map { row -> q(chapterId, row[0], row[1], row[2], row[3], row[4], row[5], row[6]) }
        }
    }
}
