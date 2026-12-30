package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Biology (Natural Science) | 100 Questions Total
 * Subject Code: 06 | Booklet Code: 480
 */
fun createEntrance2015NatBiologyQuestions(): List<ExamQuestion> =
    createEntrance2015NatBiologyPart1() + createEntrance2015NatBiologyPart2()

fun createEntrance2015NatBiologyPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_bio_q51",
        prompt = "51. Consider the following diagram showing blood circulation system in the human body. In the above diagram, the parts indicated by numbers 1, 2, 3 and 4, are respectively",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "aorta, vena cava, pulmonary vein, pulmonary artery.",
            "pulmonary artery, pulmonary vein, vena cava, aorta.",
            "pulmonary vein, aorta, vena cava, pulmonary artery.",
            "vena cava, pulmonary artery, aorta, pulmonary vein.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2015_bio_q51_circ",
        topicTag = "Double Circulation",
        explanation = "Blood leaves the heart upward to the systemic body via vessel 1 (aorta) and returns to the heart via vessel 2 (vena cava); pulmonary vessels 3 and 4 connect the heart and lungs (pulmonary vein and pulmonary artery).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q52",
        prompt = "52. Which one of the following descriptions of proteins is correctly matched with its function in a cell membrane?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Peripheral protein - anchor integral proteins to the cytoskeleton",
            "Glycoprotein - reduces the fluidity of the membrane",
            "Channel proteins - larger molecules can pass through them",
            "Carrier proteins - specific ions can pass along them",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Fluid Mosaic Model",
        explanation = "Peripheral membrane proteins attach loosely to membrane surfaces and help anchor integral proteins to the cytoskeleton. Channel proteins form pores for specific ions, while carrier proteins bind and transport larger molecules.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q53",
        prompt = "53. Suppose a hypothetical cell of 15% solute concentration is put in a beaker containing 90% water and 10% solute. In which way will the water move?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "From the cell to the beaker",
            "From the beaker to the cell",
            "Both into and out of the cell",
            "Both into and out of the beaker",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Osmosis & Water Potential",
        explanation = "The cell contains 85% water (15% solute) while the beaker has 90% water (10% solute). By osmosis, net water movement flows from higher water concentration (beaker) into the cell.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q54",
        prompt = "54. Which one of the following is an example of a learned behaviour?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Nest-building",
            "Knee-jerk reflex",
            "Weaving a web",
            "Classical conditioning",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Animal Behaviour",
        explanation = "Classical conditioning (Pavlovian associative learning) is acquired through experience, whereas nest-building, knee-jerk reflexes, and web weaving are innate.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q55",
        prompt = "55. Which one of the following is correct about transport of substances across the cell membrane?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Simple diffusion - large particles transported through channel proteins",
            "Facilitated diffusion - particles move from high water potential to lower one",
            "Passive transport - particles require energy in the form of ATP to drive the transport",
            "Active transport - particles move from low to higher concentration using carrier proteins",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Membrane Transport",
        explanation = "Active transport uses ATP energy and specific transmembrane carrier proteins (pumps) to move solutes against their concentration gradient (low to high).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q56",
        prompt = "56. Which one of the following processes of aerobic respiration takes place in the Krebs cycle?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Hydrogen atoms carried by reduced NAD and FAD are released and split into protons and electrons.",
            "Two molecules of ATP are used to phosphorylate each molecule of glucose.",
            "Two carbon group from acetyl coenzyme A reacts with a 4-carbon compound to form citrate.",
            "Fructose 1, 6-bisphosphate is split into two molecules of the three-carbon sugar GP.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Krebs Cycle",
        explanation = "In the opening step of the Krebs cycle inside the mitochondrial matrix, the 2-carbon acetyl group from acetyl-CoA condenses with 4-carbon oxaloacetate to yield 6-carbon citrate.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q57",
        prompt = "57. In the course of evolution, which of the following is true about the human brain?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Modern humans have a brain size between 0.7% and 1.0% of their body mass.",
            "Australopithecus have a brain size between 1.8% and 2.3% of their body mass.",
            "The pre-humans brain uses 80% of the resting energy requirement.",
            "Homo sapiens brain uses 25% of the resting energy requirement.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Human Evolution",
        explanation = "Modern Homo sapiens have a brain accounting for 1.8–2.3% of body mass (compared to ~0.7–1.0% in Australopithecus) and consuming roughly 25% of resting metabolic energy.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q58",
        prompt = "58. All of the following are examples of innate behaviours EXCEPT",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "training killer whales at marine parks.",
            "increasing breathing rate during exercise.",
            "producing tears when dust gets into the eyes.",
            "a fly moving its maggot into more humid environment.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Innate vs Learned Behaviour",
        explanation = "Training killer whales at marine parks relies on operant conditioning (learned behavior), whereas reflex tears, exercise hyperpnea, and kinesis/taxis in maggots are innate.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q59",
        prompt = "59. Which one of the following is an example of insight learning?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Salivation of a dog when a bell was rung in the absence of food, which was paired with the conditioned stimulus.",
            "Use of boxes, after several trials, by a chimpanzee placed in an enclosed area to obtain bananas placed on the top of an enclosure.",
            "Exhibition of modifications of natural behaviors of guide dogs, horses or zoo animals to desired behaviors.",
            "Lack of response from a lady, which sat in a shop in which a strong deodorant was continuously released from a can.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Insight Learning",
        explanation = "Wolfgang Köhler's chimpanzees stacking boxes mentally to solve the problem of reaching overhead bananas is the classic example of insight learning.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q60",
        prompt = "60. Which one of the following is an example of territorial behaviour of animals?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A male robin threatening an intruder",
            "Fixed action of zebra fish to find a mate",
            "Penguins huddling to reduce heat loss",
            "Honeybees nesting in a tree",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Social & Territorial Behaviour",
        explanation = "A male robin displaying its red breast or singing/chasing to deter an intruder defends a defined feeding/breeding territory.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q61",
        prompt = "61. One of the following renowned Ethiopian biologists has developed a vaccine for the rinderpest disease.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Professor Sebsebe Demissew",
            "Professor Yalemtsehay Mekonnen",
            "Professor Beyene Petros",
            "Professor Tilahun Yilma",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Ethiopian Scientists",
        explanation = "Professor Tilahun Yilma developed a genetically engineered recombinant vaccine against rinderpest (cattle plague), helping eradicate the disease globally.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q62",
        prompt = "62. A grade nine student has planned to study animal cells using a compound light microscope. She prepared a slide of stained human cheek cells for this purpose. Which one of the following activities should she first do?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Adjust the iris diaphragm until the maximum brightness is coming.",
            "Set up the microscope with the lowest power objective in place.",
            "Using coarse focusing knob to rotate the nosepiece for a higher magnification lens.",
            "Looking through the eyepiece lens to move the objectives down.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Microscopy",
        explanation = "Standard microscopy protocol always starts with the lowest-power objective lens clicked in place to locate the specimen easily and prevent slide damage.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q63",
        prompt = "63. Which one of the following is true about plant cells? They have",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "vacuole which controls all activities of the cell.",
            "lysosomes which contain hydrolytic enzymes.",
            "chloroplast which is filled with sap, liquids and minerals.",
            "cell wall which gives support and strengthen to the cell.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Plant Cell Organelles",
        explanation = "Plant cells possess a rigid cellulose cell wall providing structural strength and support; the nucleus controls cell activities and the central vacuole holds cell sap.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q64",
        prompt = "64. A plant cell is placed in a solution which has lower solute concentration than its contents. After a few minutes the cell will become",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("turgid.", "flaccid.", "plasmolysed.", "burst."),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Turgor & Plasmolysis",
        explanation = "In a hypotonic solution (lower solute concentration externally), water enters the plant cell by osmosis until internal turgor pressure pushes against the rigid cell wall, making it turgid without bursting.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q65",
        prompt = "65. Which one of the following is correct about human food digestion?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The stomach physically breaks down the ingested food.",
            "Mouth use protease enzyme to breakdown proteins.",
            "Large intestine is the site of lipid hydrolysis.",
            "The small intestine is site of absorption of digested molecules.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Human Digestive System",
        explanation = "The small intestine—lined with folded villi and microvilli—is the principal site for both final enzymatic digestion and absorption of simple sugars, amino acids, and fatty acids.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q66",
        prompt = "66. Sickle cell anemia is caused by the replacement of glutamic acid by valine at a specific position in the beta chains of hemoglobin. This change is an example of which mutation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Addition", "Substitution", "Inversion", "Deletion"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Gene Mutations",
        explanation = "Sickle-cell anemia arises from a single-nucleotide point substitution (A → T) in the β-globin gene, substituting valine for glutamic acid at position 6.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q67",
        prompt = "67. Stanley Miller conducted spark-discharge experiment by taking a mixture of gases that he thought to represent the primitive atmosphere of the Earth. All of the following were found in his gas mixture EXCEPT",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("NH₃", "CH₄", "H₂", "CO₂"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Origin of Life",
        explanation = "The classic 1953 Miller–Urey reducing atmosphere flask contained methane (CH₄), ammonia (NH₃), hydrogen (H₂), and water vapor (H₂O), not carbon dioxide (CO₂).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q68",
        prompt = "68. Which one of the following sentences explains the Darwin theory of evolution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Environment changes, creating a need for organism to change.",
            "There is a natural variation in features that are heritable.",
            "New features acquired in lifetime are passed to the offspring.",
            "There is development of new feature in order to survive.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Darwin's Natural Selection",
        explanation = "Darwin's theory of evolution by natural selection rests on pre-existing heritable variation within populations rather than Lamarckian acquired needs or traits.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q69",
        prompt = "69. Comparative anatomy provides evidence of evolution because it",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "looks at structural similarities of organisms.",
            "has remains of animals and plants from the remote past.",
            "has an impression of animal even if the actual parts are missing.",
            "studies the development of the embryos of vertebrates.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Evidence for Evolution",
        explanation = "Comparative anatomy compares homologous structures (such as the pentadactyl limb) across species to trace shared evolutionary ancestry.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q70",
        prompt = "70. About 3 million years ago the Isthmus of Panama separated the shrimp population of the Caribbean Sea and created two populations of shrimps, one on either side of the isthmus. They still look remarkably similar, but they do not interbreed with each other. Which type of isolation is described by this scenario?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Seasonal isolation",
            "Geographical isolation",
            "Behavioural isolation",
            "Temporal isolation",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Speciation & Isolating Mechanisms",
        explanation = "A physical land barrier (the Isthmus of Panama) dividing one ancestral marine population into two allopatric groups is geographical isolation.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q71",
        prompt = "71. In a metabolic pathway, the end-product inhibition occurs when the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "last product of the pathway inhibits the last enzymatic reaction.",
            "first product of the pathway inhibits the last enzymatic reaction.",
            "first product of the pathway inhibits the third enzyme of the reaction.",
            "last product of the pathway inhibits the first enzymatic reaction.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Feedback Inhibition",
        explanation = "In feedback (end-product) inhibition, accumulation of the final product allosterically inhibits the first committed enzyme of the pathway to avoid wasteful overproduction.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q72",
        prompt = "72. The following graph shows the rate of reaction of catalase enzyme at a constant temperature and at different substrate concentration (in %). From the above graph, we can conclude that catalase was functional with its minimum turnover rate from substrate concentration of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.4 to 0.5.", "0.1 to 0.2.", "0.5 to 0.6.", "0.3 to 0.4."),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2015_bio_q72_catalase",
        topicTag = "Enzyme Kinetics",
        explanation = "Reaction velocity (and per-enzyme turnover rate) increases monotonically with substrate % until V_max plateau near 0.5–0.6%. Among the given ranges, catalase exhibits its lowest turnover rate in the 0.1% to 0.2% interval.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q73",
        prompt = "73. Which one of the following statements is correct about the description of the cell theory?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Schleiden and Schwann stated that all cells come from pre-existing cells.",
            "Virchow stated that cell is the unit of structure, physiology and organization of living things.",
            "Modern cell theory states that cells contain hereditary information that passes from cell to cell.",
            "Spontaneous generation theory states that all cells have basically different chemical composition.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Cell Theory",
        explanation = "Modern cell theory adds that cells contain genetic/hereditary information (DNA) passed to daughter cells during division and that energy flow occurs within cells.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q74",
        prompt = "74. A student measured the diameter of onion epidermal cells at a magnification of 100X using a field of view adjusted to 2mm by stage micrometer. What would be the diameter of individual cells if 8 cells fit into the field of view of the microscope at 100X magnification?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("250 μm", "200 μm", "150 μm", "300 μm"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Microscopy Calculations",
        explanation = "Field of view diameter = 2 mm = 2000 μm. Individual cell diameter = 2000 μm / 8 cells = 250 μm.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q75",
        prompt = "75. Which of the following characteristics of cells is found only in prokaryotic cell?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Division of labor within the cell",
            "Continuous loop of DNA",
            "10 - 100 μm long",
            "Higher level of complexity",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Prokaryotic vs Eukaryotic Cells",
        explanation = "Prokaryotes possess a single circular ('continuous loop') chromosome free in the nucleoid region rather than linear membrane-bound nuclear chromosomes.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q76",
        prompt = "76. Which one of the following sentences is true about viruses?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "AIDS is caused by a DNA virus.",
            "Corona virus is a DNA virus.",
            "Swine flu is caused by an RNA virus.",
            "Herpes simplex is a DNA virus.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Virology",
        explanation = "Herpes simplex is a double-stranded DNA virus, whereas HIV (AIDS) and coronaviruses are RNA viruses (note: swine flu/influenza A is also an RNA virus).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q77",
        prompt = "77. The following steps are involved when HIV infects its host cell in the human body:\n1. Conversion of viral RNA into DNA and its incorporation into cell's DNA.\n2. Viral DNA's transcription into viral RNA and production of proteins.\n3. Assemblage of new viral particles from RNA, proteins and Reverse Transcriptase\n4. The binding of gp120 of HIV to CD4 of a T-Lymphocyte\n5. Fusion of HIV with the plasma membrane of the host cell\n6. Release of its RNA and reverse transcriptase into the cell.\nThe logical order of the steps listed above would be",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "4, 5, 6, 1, 2, 3.",
            "4, 2, 5, 6, 1, 3.",
            "4, 6, 5, 2, 1, 3.",
            "4, 1, 2, 5, 6, 3.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "HIV Replication Cycle",
        explanation = "HIV infection proceeds sequentially: gp120–CD4 attachment (4) → membrane fusion (5) → entry of RNA & reverse transcriptase (6) → reverse transcription & integration (1) → transcription/translation (2) → viral assembly (3).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q78",
        prompt = "78. Which one of the following bacteria produces ammonium ion by forming a symbiotic association with peas and beans?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Klebsiella", "Azotobacter", "Pseudomonas", "Rhizobium"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Nitrogen Cycle & Symbiosis",
        explanation = "Rhizobium bacteria colonize root nodules of legumes (peas and beans), symbiotically fixing atmospheric N₂ into ammonium ions.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q79",
        prompt = "79. This item is based on the diagram which depicts the water cycle. In the diagram, the letters A, B, C and D respectively represent",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "evaporation, transpiration, condensation, precipitation.",
            "evaporation, precipitation, transpiration, condensation.",
            "evaporation, transpiration, precipitation, condensation.",
            "evaporation, precipitation, condensation, transpiration.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2015_bio_q79_watercycle",
        topicTag = "Water Cycle",
        explanation = "Water vapor rises from the sea via evaporation (A) and from vegetation via transpiration (B), cools into clouds by condensation (C), and falls to land as precipitation (D).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q80",
        prompt = "80. Which one of the following comparisons is true about primary and secondary successions? Secondary succession has",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "reduced species diversity.",
            "reduced total biomass of the community.",
            "has slower progress to reach to the climax.",
            "more stable community.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Ecological Succession",
        explanation = "Because pre-existing soil, nutrients, and seeds remain intact, secondary succession builds rapidly toward higher biomass, greater species richness, and a more stable community.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q81",
        prompt = "81. Which one of the following sentences describes the tropical rainforest biome? It has",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "poor and thin soil.",
            "sparse - succulent plants.",
            "frozen and rocky soil.",
            "migrating animals.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Biomes",
        explanation = "Tropical rainforests have surprisingly thin, nutrient-poor soils because rapid decomposition and heavy rains leach minerals quickly while nutrients stay locked in dense plant biomass.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q82",
        prompt = "82. Fresh water biomes like streams and rivers are characterized by the presence of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "corals, crabs and planktons.",
            "algae, planktons and fish.",
            "corals, kelps and angler fish.",
            "angler fish, algae and crabs.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Aquatic Biomes",
        explanation = "Freshwater rivers and streams support algae, freshwater plankton, invertebrates, and fish (corals, kelps, and deep-sea anglerfish are marine).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q83",
        prompt = "83. Which one of the following statements correctly describes intra-specific and inter-specific competitions? In intra-specific competition the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "competition is less severe but in inter-specific competition it is more.",
            "competition is for a few requirements but in inter-specific competition the competition is for all requirements.",
            "competing individuals have similar adaptation but in inter-specific competition the adaptation is different.",
            "competing individuals belong to different species but in inter-specific competition the individuals are of the same species.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Community Interactions",
        explanation = "Intraspecific competition occurs among members of the same species sharing virtually identical adaptations and ecological requirements; interspecific competitors belong to different species with differing adaptations.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q84",
        prompt = "84. Which one of the following stages of cell division is correctly described in meiosis II?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Prophase II - pairs of homologous chromosomes split up",
            "Anaphase II - chromatids from each chromosome separate",
            "Metaphase II - chromosomes pair and exchange segments",
            "Telophase II - two haploid cells are produced",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Meiosis II",
        explanation = "During Anaphase II, centromeres divide and sister chromatids separate toward opposite poles, culminating in four haploid gametes at Telophase II.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q85",
        prompt = "85. Which one of the following events is an example of a sex influenced trait?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Pattern baldness",
            "Lactation",
            "Retinitis pigmentosa",
            "Undescended testicles",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Sex-Influenced Inheritance",
        explanation = "Pattern baldness is an autosomal trait whose dominance is influenced by sex hormones (dominant in males, recessive in females), unlike sex-limited lactation.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q86",
        prompt = "86. Which of the following processes takes place when lactate is produced?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "NAD and FAD are regenerated from reduced NAD and FAD.",
            "ATP is produced through oxidative phosphorylation.",
            "Protons accumulation created in the inter-membrane space.",
            "Reduced NAD supplies hydrogen and becomes oxidized itself.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Anaerobic Respiration",
        explanation = "During lactic acid fermentation, reduced NAD (NADH) donates hydrogen to pyruvate to form lactate, regenerating oxidized NAD⁺ so glycolysis can continue without FAD or mitochondria.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q87",
        prompt = "87. Which one of the following structures of the photosystem is correctly related with its function?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Chlorophyll a - a reaction center molecule",
            "Antenna complex - light dependent reaction begins",
            "Carotenoid - provides the hydrogen ions",
            "Thylakoid - absorbs blue and red pigments",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Photosystems & Pigments",
        explanation = "Specialized chlorophyll a dimers (P680 / P700) serve as the reaction center of Photosystems I and II, where light energy triggers photoexcitation of electrons.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q88",
        prompt = "88. What happens during the electron transport system of respiration? The",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "four-carbon compound undergoes molecular transformation to generate oxaloacetate.",
            "hydrogen atoms carried by FADH and NADH are released and split into protons and electrons.",
            "citrate loses a carbon atom to form a five-carbon atom compound and CO₂.",
            "five carbon compound is further decarboxylated to form a four-carbon compound.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Oxidative Phosphorylation",
        explanation = "In the mitochondrial electron transport chain, NADH and FADH₂ donate hydrogen atoms, which dissociate into H⁺ protons and high-energy electrons used to generate ATP.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q89",
        prompt = "89. During light independent reactions of photosynthesis, glucose is synthesized through",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "synthesis of reduced NADP that provides hydrogen ion.",
            "six turns of the Calvin cycle to make one molecule of glucose.",
            "release of hydrogen ions at the electron transport chain.",
            "transmission of electrons to the inside of the thylakoid.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Calvin Cycle",
        explanation = "Each turn of the Calvin cycle fixes one CO₂ molecule, so six full turns are required to fix six carbons into one 6-carbon glucose molecule.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q90",
        prompt = "90. Which one of the following factors of photosynthesis is correctly matched with its effect?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "CO₂ concentration - limits the reactions by influencing rate of initial reaction with RuBP",
            "Low temperature - limits the rate of reactions by reducing the number of electrons in the chlorophyll",
            "Low Rubisco - limits the number of reactions in the light dependent reaction",
            "Light intensity - limits the rate of ATP synthase enzyme action in light dependent reactions",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Limiting Factors in Photosynthesis",
        explanation = "Carbon dioxide availability directly governs the rate at which RuBisCO fixes CO₂ with ribulose bisphosphate (RuBP) in the first step of the Calvin cycle.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q91",
        prompt = "91. Which one of the following monohybrid crosses can be a test cross?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Rr × Rr", "RR × Rr", "RR × rr", "RR × RR"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Test Cross",
        explanation = "A test cross breeds an organism expressing a dominant phenotype (RR or Rr) with a homozygous recessive tester (rr) to reveal the unknown parent's genotype.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q92",
        prompt = "92. Which of the following is different from the rest with regard to conservation of vegetation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Using local practices for conservation",
            "Replanting of land with endemic species",
            "Replanting indigenous tree species",
            "Large scale introduction of exotic plants",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Conservation Biology",
        explanation = "Massive planting of non-native (exotic) species can become invasive, outcompete native flora, and degrade ecosystems, whereas the other practices promote native conservation.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q93",
        prompt = "93. In the nervous co-ordination system, which of the following statements explains the synapse? It is a",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "chemical that transmits nerve impulses across the nervous system.",
            "part of the skull that encloses brain for the purpose of protection.",
            "junction between two neurons or a neuron and a muscle.",
            "short term change in the electrical potential on the surface of cells.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Nervous System & Synapses",
        explanation = "A synapse is the microscopic functional junction across which signals pass from one neuron to another neuron or an effector cell (such as a muscle fiber).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q94",
        prompt = "94. Two students want to demonstrate a simple spinal reflex action using the knee jerk reflex. One of them sits down with one leg loosely crossed over the other. The other hits the crossed leg just below the knee cap gently but firmly using the edge of his hand. Which one of the following situations will happen during this demonstration? The",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "impulse travels to the brain.",
            "hit ligament stretches the muscle.",
            "lower leg will jerk downwards and inwards.",
            "impulse travels to quadriceps muscle from the brain.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Spinal Reflexes",
        explanation = "Tapping the patellar tendon pulls and stretches the quadriceps muscle spindle, initiating a monosynaptic spinal reflex arc that kicks the lower leg upward/outward.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q95",
        prompt = "95. Which of the following eye structures is correctly matched with its function?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Pupil - serves as the eye's protective outer layer.",
            "Iris - controls the amount of light entering the eye.",
            "Cornea - provides nutrition to the retina.",
            "Choroid - bends the light into the eye.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Sense Organs & The Eye",
        explanation = "The muscular iris contracts or dilates the pupil opening to regulate the amount of light reaching the retina (cornea refracts light; choroid nourishes; sclera protects).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q96",
        prompt = "96. In the CAM photosynthetic pathway,",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "malate is stored in the mesophyll cells during the day.",
            "glucose is synthesized in the bundle sheath cell during night.",
            "ATP and NADPH are produced during the night.",
            "the C4 stage and the Calvin cycle are separated in time.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "C4 & CAM Photosynthesis",
        explanation = "CAM desert plants open stomata at night to fix CO₂ into malate and run the Calvin cycle during daylight using stored malate—a temporal (time-based) separation.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q97",
        prompt = "97. In Gram staining, if some bacteria retain the crystal violet after counter staining, then the bacteria is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Gram positive.",
            "Gram negative.",
            "Gram intermediate.",
            "Gram variable.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Microbiology & Gram Stain",
        explanation = "Gram-positive bacteria have thick peptidoglycan cell walls that trap the crystal violet–iodine complex during alcohol decolorization, staining purple.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q98",
        prompt = "98. Which one of the following sentences explains the mechanism of bacterium to produce disease?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Its hyphae secretes enzymes which digest substances in the tissue.",
            "It enters into the living cells and disrupts the metabolic systems.",
            "It attaches with white blood cells and destroy the immune system.",
            "Its genetic material is incorporated into the cell for instruction.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Bacterial Pathogenesis",
        explanation = "Pathogenic bacteria damage hosts by invading tissues/cells, releasing toxins, and disrupting normal metabolic functions (hyphae belong to fungi; immune WBC destruction and genetic takeover describe viruses such as HIV).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q99",
        prompt = "99. Which one of the following sentences explains the role of bacteria in genetic engineering? They are used to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "isolate genes from donor DNA.",
            "open up a plasmid.",
            "cut genes from donor DNA.",
            "contain a recombinant plasmid.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Genetic Engineering",
        explanation = "Host bacteria (e.g., E. coli) take up and harbor recombinant plasmids to replicate the cloned gene and synthesize foreign proteins such as insulin (restriction enzymes cut/open DNA).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q100",
        prompt = "100. Which one of the following sentences describes a virus? It",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "has differentiated organelles.",
            "is saprophytic.",
            "is acellular.",
            "undergoes respiration.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Characteristics of Viruses",
        explanation = "Viruses are acellular obligate intracellular parasites lacking cytoplasm, organelles, or independent cellular respiration.",
    ),
)
