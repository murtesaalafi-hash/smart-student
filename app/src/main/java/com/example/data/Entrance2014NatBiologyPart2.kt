package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Biology (Natural Science)
 * Subject Code: 06 | Booklet Code: 154 | Questions 51 – 100
 */
fun createEntrance2014NatBiologyQuestions(): List<ExamQuestion> =
    createEntrance2014NatBiologyPart1() + createEntrance2014NatBiologyPart2()

fun createEntrance2014NatBiologyPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_bio_q51",
        prompt = "51. What is the significance of Australopithecus afarensis in the study of human evolution? To confirm",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "evolution of bipedalism before large brains",
            "divergent evolution of Homo erectus from Homo hablis",
            "true common ancestor of chimpanzees and humans",
            "convergent evolution of Homo neanderthalensis and Homo erectus",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Human Evolution",
        explanation = "Fossils of Australopithecus afarensis (such as Lucy, discovered in Hadar, Ethiopia) show ape-sized cranial capacity paired with pelvis and leg bones adapted for upright walking, proving bipedalism evolved long before brain enlargement.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q52",
        prompt = "52. Instinctive behavior",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is common to all members of a species.",
            "varies from individual to individual.",
            "may be modified by new experiences.",
            "develops through trial and error.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Animal Behavior",
        explanation = "Instinctive (innate) behavior is genetically programmed, performs correctly on the first attempt without prior learning, and is shared uniformly by all members of a species.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q53",
        prompt = "53. Which one of the following statements is an example of latent learning?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The random movement of woodlice in response to changes in light intensity and humidity.",
            "Knowledge of a mouse about the immediate environment of its burrow may help it escape from predator.",
            "Foraging bees returning from successful trip dance on the honey comb to recruit others to harvest a new.",
            "Female baboon turns its buttock toward the dominant male to signify readiness to mate.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Learned Behavior",
        explanation = "Latent learning occurs when an animal explores and stores spatial or environmental knowledge without immediate reward, then applies it later when needed—such as a mouse memorizing escape routes around its burrow before a predator appears.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q54",
        prompt = "54. Which one of the following is correct about the action of apoenzymes and coenzymes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Coenzymes bind with cofactors to form an active enzyme.",
            "Apoenzymes bind with enzymes to give catalytic activity.",
            "Both apoenzymes and coenzymes combine with cofactors to form a non-active enzyme.",
            "Coenzymes bind with enzymes to give catalytic activity.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Enzymes & Cofactors",
        explanation = "An apoenzyme is the inactive protein portion of a conjugated enzyme; it requires binding to a non-protein coenzyme or cofactor to form the catalytically active holoenzyme.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q55",
        prompt = "55. Consider the following statements.\nI. Genetically determined and common to all members of a species.\nII. The behavior may be modified by new experiences.\nIII. Behavior is fully functional at the first attempt.\nIV. Generally there is no modification of the behavior.\nWhich numbers describe innate and learned behaviors?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Innate: III, IV and Learned: I, II",
            "Innate: I, II and learned: III, IV",
            "Innate: II, III, IV and Learned: I",
            "Innate: I, III, IV and Learned: II",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Innate vs Learned Behavior",
        explanation = "Innate behavior is genetically determined (I), functional on the first attempt (III), and relatively fixed/unmodified (IV). Learned behavior develops and is modified through new experiences (II).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q56",
        prompt = "56. Which one of the following is an example of social behavior?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Exaggeration of size by fluffing up of feathers",
            "Singing of frogs on spring nights",
            "Marking a territory with urine",
            "Caring for offspring that are not one's own",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Social Behavior",
        explanation = "Alloparenting / altruistic care for unrelated or kin offspring within a colony or group (such as worker honeybees or cooperative breeders) is a hallmark of social behavior, whereas agonistic displays, mating calls, and territorial marking are individual/reproductive or territorial behaviors.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q57",
        prompt = "57. Consider the following reaction.\nReactant A + Reactant B + Enzyme → Intermediate → Product AB + Enzyme?\nAt which point are the chemical bonds weakened? At the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("intermediate", "reactant A", "reactant B", "product AB"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Enzyme Catalysis",
        explanation = "When substrates bind the enzyme active site to form the enzyme-substrate intermediate (transition state), the enzyme distorts and weakens existing chemical bonds, lowering the activation energy needed to form product AB.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q58",
        prompt = "58. How do enzymes bind and act on their substrates? By using the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "lock-and-key model and reducing energy of the substrate",
            "induced-fit model and providing extra energy for the substrate",
            "lock-and-key model and changing themselves into products",
            "induced-fit model and putting the substrates under tension",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Enzyme Mechanism",
        explanation = "According to Koshland's induced-fit model, substrate binding induces a slight conformational change in the active site that molds around the substrate and puts chemical bonds under physical tension/strain to catalyze the reaction.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q59",
        prompt = "59. Which of the following external factors influence the turnover rate of enzymes by completely damaging their tertiary structure?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Competitive inhibitors",
            "Substrate concentration",
            "Reversible inhibitors",
            "Temperature and pH",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Enzyme Denaturation",
        explanation = "Excessively high temperatures disrupt hydrogen bonds and hydrophobic interactions, while extreme pH alters ionic bonds stabilizing the 3D tertiary structure—both causing irreversible denaturation of the active site.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q60",
        prompt = "60. During baking of injera, the CO₂ produced by yeast is used to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "kill contaminants that spoil injera.",
            "give injera its typical texture.",
            "bake injera with low temperature.",
            "increase the shelf life of injera.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Biotechnology & Fermentation",
        explanation = "During teff batter fermentation, yeast produces carbon dioxide bubbles that expand during baking on the mitad, producing the characteristic spongy honeycomb 'eyes' and texture of injera.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q61",
        prompt = "61. The nerve impulse is transmitted from one neuron to another by a neurotransmitter at the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("axon.", "cell body.", "synapse.", "myelin sheath."),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Nervous System",
        explanation = "At a chemical synapse—the junction between two neurons—an arriving action potential triggers release of neurotransmitter molecules across the synaptic cleft to stimulate the next neuron.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q62",
        prompt = "62. What happens if the axon is stimulated? Formation of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "negative charge in both sides of the axon",
            "negative charge inside the axon",
            "positive charge inside the axon",
            "positive charge outside of the axon",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Action Potential",
        explanation = "Stimulating an axon beyond threshold opens voltage-gated Na⁺ channels, allowing sodium ions to rush inward and reverse the membrane potential so the inside becomes positive (+40 mV, depolarization).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q63",
        prompt = "63. Assume you wanted to demonstrate a simple reflex action using the knee jerk reflex. You asked a friend to sit with one leg crossed over the other. Which one of the following indicates the correct demonstration?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Pulling down your friend's leg that is followed by downward movement",
            "Hitting your friend on the toes followed by sudden upward movement of the leg",
            "Bending up your friend's leg followed by downward movement of the leg",
            "Hitting your friend below the knee cap followed by a sudden upward movement",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Reflex Action",
        explanation = "Tapping the patellar tendon just below the kneecap (patella) stretches the quadriceps muscle spindle, triggering a monosynaptic spinal reflex that contracts the quadriceps and kicks the lower leg upward.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q64",
        prompt = "64. A finch with an average length beak was not able to obtain insects out of the cracks in the bark of trees as well as one with a longer beak. It was also not able to crush seeds as well as one with a shorter beak. Over time, those with the longer beaks and those with the shorter beaks increased in numbers, while those with average length beaks decreased in number. Which type of selection has been operated in this scenario?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Disruptive", "Directional", "Behavioral", "Stabilising"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Natural Selection",
        explanation = "Disruptive selection favors both extreme phenotypes (short seed-crushing beaks and long insect-probing beaks) over the intermediate phenotype (medium-length beaks).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q65",
        prompt = "65. This item is based on the diagram of the human ear shown below. What is the name of the human ear part represented by letter 'F' in the diagram?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Semicircular canal", "Sacculus", "Utriculus", "Cochlea"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Sense Organs — Ear",
        diagramId = "e2014_bio_q65_ear",
        explanation = "Label 'F' points to the coiled, snail-shell-shaped structure in the inner ear: the cochlea, which houses the organ of Corti and transduces sound vibrations into nerve impulses.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q66",
        prompt = "66. The cell theory states that cells",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "contain different organelles with no specialization.",
            "have basically different composition.",
            "come from pre-existing cells by division.",
            "come from non-living objects.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Cell Theory",
        explanation = "One of the core postulates of the cell theory (contributed by Rudolf Virchow) is that all new cells arise only from pre-existing living cells by cell division.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q67",
        prompt = "67. Which type of chromosome mutation causes leukemia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Duplication", "Insertion", "Inversion", "Deletion"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Mutations",
        explanation = "In the Grade 12 curriculum classification of chromosomal mutations, chronic myeloid leukaemia is associated with loss of genetic material from chromosome 22 (classified as a deletion in the textbook summary).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q68",
        prompt = "68. Which theory of the origin of life states that life has no beginning or ending?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Cosmozoan theory",
            "Special creationism",
            "Eternity theory",
            "Biochemical theory",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Origin of Life",
        explanation = "The eternity theory proposes that life has always existed in the universe with neither a beginning nor an end, never emerging from non-living matter.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q69",
        prompt = "69. Which one of the following is paleontological evidence of evolution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The presence of homologous structures in living organisms",
            "Traces of organisms from the remote past",
            "Similarities in the DNA base sequences of different organisms",
            "Similarities in the development of embryos in different organisms",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Evidence of Evolution",
        explanation = "Paleontology is the study of fossils—remains or traces of ancient organisms preserved in sedimentary rocks—providing direct historical evidence of evolutionary change over geological time.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q70",
        prompt = "70. This item is based on the diagram of a chloroplast shown below. In the diagram of the chloroplast, what are the sites of the light-dependent and light-independent reactions of photosynthesis respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3 and 4", "1 and 2", "2 and 1", "4 and 3"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Photosynthesis",
        diagramId = "e2014_bio_q70_chloroplast",
        explanation = "In the chloroplast diagram, 2 indicates the stacked thylakoid membranes (granum), where light-dependent reactions capture light energy to make ATP and NADPH; 1 indicates the surrounding stroma fluid, where the Calvin cycle (light-independent reaction) fixes CO₂.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q71",
        prompt = "71. A colour blind daughter can be born when the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "mother is colour blind and the father is normal.",
            "father is colour blind and the mother is normal.",
            "mother is carrier and the father is colour blind.",
            "father is normal and the mother is carrier.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sex-Linked Inheritance",
        explanation = "Red-green colour blindness is X-linked recessive (Xᵇ). A daughter needs two recessive alleles (XᵇXᵇ)—one from a colour-blind father (XᵇY) and one from a mother who carries at least one Xᵇ allele (carrier XᴮXᵇ or affected XᵇXᵇ).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q72",
        prompt = "72. A farmer cut off several regions of a stem near to the buds of a plant. He removed some of the leaves and dipped the cuts end in some hormones rooting powder and planted the cuttings in a compost. He kept the cuttings well watered and within a few weeks they developed their own root system and became new independent plants. Which one of the following is correct about this experiment? The new plants are most probably",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "phenotypically and genotypically different from the parent plant and from each other.",
            "genetically and phenotypically identical to the parent plant and to each other.",
            "genotypically identical but phenotypically different from the parent.",
            "phenotypically identical but genetically different from each other.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Asexual Propagation",
        explanation = "Growing new plants from stem cuttings is vegetative propagation driven solely by mitosis, producing clones that are genetically and (under uniform conditions) phenotypically identical to the parent and to each other.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q73",
        prompt = "73. During DNA replication",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "DNA helicase transports nucleotides that are used to build the new DNA.",
            "the base sequence in the new DNA will be slightly changed from the parent DNA.",
            "DNA polymerase assembles new nucleotides into a new strand.",
            "the parent DNA will become different from the daughter DNA.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "DNA Replication",
        explanation = "DNA helicase unzips the double helix by breaking hydrogen bonds, and DNA polymerase synthesizes the new complementary strand by assembling free DNA nucleotides along each template strand.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q74",
        prompt = "74. With four different bases to work with, there are 64 possible triplet codes, but only 20 amino acids are used to make all the different proteins. This is because the DNA code is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "degenerate code.",
            "non-overlapping code.",
            "semi conservative code.",
            "universal code.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Genetic Code",
        explanation = "Because 64 triplet codons encode only 20 amino acids (plus 3 stop signals), most amino acids are specified by more than one codon—a property called degeneracy of the genetic code.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q75",
        prompt = "75. If mRNA brings the code \"UGA\" into the ribosome",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "translation ceases and protein synthesis terminates.",
            "tRNA will bring the amino acid methionine.",
            "ribosome will initiate protein synthesis.",
            "tRNA will bring \"UGA\" anticodon.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Translation & Stop Codons",
        explanation = "UGA is one of the three nonsense/stop codons (UAA, UAG, UGA). No tRNA carries an amino acid for it; instead, a release factor binds and terminates polypeptide synthesis.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q76",
        prompt = "76. Breakdown of the thick spongy wall of the uterus at the end of the menstrual cycle is associated with the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "formation of the corpus luteum.",
            "maturation of the follicle.",
            "decrease in progesterone and estrogen concentration.",
            "increase in oestrogen and progesterone concentration.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Menstrual Cycle",
        explanation = "When fertilization does not occur, the corpus luteum degenerates, causing blood levels of progesterone and oestrogen to drop sharply; this triggers shedding of the thickened endometrium (menstruation).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q77",
        prompt = "77. The first incubation period of HIV is characterized by a duration of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "20 years before all the symptoms appear in well-nourished people.",
            "2 weeks to produce enough antibodies.",
            "3-12 weeks when mild symptoms are manifested.",
            "2-3 years for the progress of infection to AIDS.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "HIV/AIDS Stages",
        explanation = "In Stage 1 (initial/acute incubation phase) of HIV infection, lasting roughly 3–12 weeks, individuals may develop mild flu-like symptoms (fever, rash, swollen glands) while seroconverting.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q78",
        prompt = "78. Which one of the following is a behavioral method of temperature regulation in homoiotherms?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Piloerection", "Licking", "Aestivation", "Vasodilation"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Homeostasis & Thermoregulation",
        explanation = "Licking limbs or fur (seen in mammals such as cats and kangaroos) is a behavioral thermoregulatory response that cools the body through saliva evaporation, whereas piloerection and vasodilation are physiological responses and aestivation is seasonal dormancy mainly in poikilotherms.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q79",
        prompt = "79. What will happen if the water content of the blood is too high?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The second coiled tubule of the kidney becomes more permeable.",
            "Antidiuretic hormone secretion decreases.",
            "Osmoreceptors stimulate pituitary gland to release ADH.",
            "The kidney reabsorbs more water back into the blood.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Osmoregulation",
        explanation = "When blood water potential is high (low solute concentration), hypothalamic osmoreceptors signal the pituitary gland to decrease ADH secretion, making collecting ducts less permeable so excess water is excreted in dilute urine.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q80",
        prompt = "80. The movement of water from the roots up to the top leaves of tall trees is carried out by",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "loss of water by transpiration and its replacement by osmosis.",
            "active transport in the roots and osmosis in the leaves.",
            "the low cohesive and adhesive forces of water in the xylem.",
            "active transport in both the roots and leaves.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Plant Transport",
        explanation = "Transpiration pull—driven by evaporation of water from leaf mesophyll cells—creates negative tension in the xylem, drawing a continuous cohesive water column upward that is replenished from soil into roots by osmosis.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q81",
        prompt = "81. From the following options, which one contains the steps of writing a scientific report in the correct order?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Title → Prediction → Hypothesis → Procedure → Evaluation → Conclusion → Results → Acknowledgement",
            "Title → Hypothesis → Prediction → Procedure → Results → Conclusion → Evaluation → Acknowledgement",
            "Title → Hypothesis → Prediction → Evaluation → Results → Procedure → Conclusion → Acknowledgement",
            "Title → Hypothesis → Procedure → Prediction → Results → Conclusion → Evaluation → Acknowledgement",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Scientific Method",
        explanation = "A formal scientific report proceeds logically: Title → Hypothesis → Prediction → Procedure (Method) → Results → Conclusion → Evaluation → Acknowledgement.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q82",
        prompt = "82. What type of force is responsible if a stool solution is placed in a centrifuge, spins the tube at high speed and the solid particles are forced to settle down at the bottom?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Cohesive force",
            "Adhesive force",
            "Centripetal force",
            "Gravitational force",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Biological Apparatus",
        explanation = "High-speed rotation in a centrifuge exerts centripetal force on the suspended tube contents, rapidly sedimenting denser solid particles at the bottom according to mass and density.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q83",
        prompt = "83. Ten percent of attendants of a wedding ceremony were sick just after having lunch at the ceremony. What should a student do first to prove scientifically that the sickness was actually linked to the food eaten at the ceremony? She should",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "give drugs to the sick individuals before they contaminate others.",
            "take food sample to a laboratory and analyze the presence of toxin.",
            "ask herself why ten percent of the attendants were sicked.",
            "take stool sample of the sick individuals and analyze the presence of toxins.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Scientific Investigation",
        explanation = "To test whether the food caused the outbreak, collecting samples of the suspected meal for laboratory analysis directly checks whether the causative toxin or pathogen is present in the food itself.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q84",
        prompt = "84. Which one of the following importance of water is directly related with its ideal viscosity?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Transport medium",
            "Habitat for aquatic animals",
            "Reactant in photosynthesis",
            "Reaction medium",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Properties of Water",
        explanation = "Water's low (ideal) viscosity allows it to flow easily through narrow xylem vessels, phloem sieve tubes, and animal capillaries without excessive resistance, making it an ideal transport medium.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q85",
        prompt = "85. Which property of water prevents ponds from drying during the long dry season? High",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "viscosity property",
            "latent heat of vaporization",
            "transparent ability",
            "surface tension",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Properties of Water",
        explanation = "Water has a very high latent heat of vaporization due to extensive hydrogen bonding, meaning a large amount of solar heat energy is needed to evaporate it, keeping ponds from drying rapidly.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q86",
        prompt = "86. In the above comparison table, X, Y, and Z can be respectively stated as",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Linear, present, present (70S)",
            "Circular, present, present (70S)",
            "Linear, present, present (80S)",
            "Circular, present, present (80S)",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Prokaryotes vs Eukaryotes",
        contextPassage = """
Comparison Table: Prokaryotes vs Eukaryotes
Feature        | Prokaryotes    | Eukaryotes
DNA            | X              | Linear
Mitochondria   | Absent         | Y
Ribosomes      | Present (70S)  | Z
Cell membrane  | Present        | Present
""".trimIndent(),
        explanation = "Prokaryotes possess circular DNA (X = Circular) without membrane-bound organelles. Eukaryotes possess mitochondria (Y = present) and larger 80S cytoplasmic ribosomes (Z = present (80S)).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q87",
        prompt = "87. Which one of the following is NOT the function of the plasma membrane in eukaryotic cells?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Isolating the cell from the external environment",
            "Transferring chemical energy from carbohydrates to ATP",
            "Responding to external signals",
            "Exchanging materials and information",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Cell Organelles",
        explanation = "Transferring chemical energy from carbohydrates to ATP (cellular respiration) occurs in the cytoplasm and mitochondria, whereas the eukaryotic plasma membrane bounds the cell, receives signals, and regulates exchange.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q88",
        prompt = "88. Which one of the following is correct with respect to the structural components of the plasma membrane?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Integral proteins are found inserted in the lipid bilayer.",
            "Peripheral proteins are located outside the lipid bilayer.",
            "Channel proteins cover the outer layer of the lipid bilayer.",
            "Glycoproteins are found on the cytoplasmic side of the cell membrane.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Fluid Mosaic Model",
        explanation = "Integral (intrinsic) membrane proteins span or embed deeply within the hydrophobic interior of the phospholipid bilayer. Glycoproteins face the extracellular side for cell recognition.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q89",
        prompt = "89. Suppose three potato cylinders were kept in 25%, 15% and 5% sucrose solution respectively and a fourth cylinder was placed in distilled water. Which of the cylinders will be more flaccid? The cylinder in",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "5% solution",
            "15% solution",
            "distilled water",
            "25% solution",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Osmosis",
        explanation = "The 25% sucrose solution is the most hypertonic (lowest water potential), so the potato cylinder immersed in it loses the greatest amount of water by osmosis and becomes most flaccid.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q90",
        prompt = "90. The three different solutions in which the red blood cells were placed in order of X, Y, Z were",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "isotonic, hypertonic, hypotonic.",
            "hypotonic, isotonic, hypertonic.",
            "hypotonic, hypertonic, isotonic.",
            "hypertonic, hypotonic, isotonic.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Osmosis in Animal Cells",
        contextPassage = """
Red Blood Cell Osmosis Experiment:
Solutions | Changes observed on RBCs
X         | Shrink (Crenation)
Y         | Burst (Haemolysis)
Z         | No change
""".trimIndent(),
        explanation = "In a hypertonic solution (X), water leaves RBCs by osmosis causing them to shrink; in a hypotonic solution (Y), water enters until RBCs swell and burst; in an isotonic solution (Z), net water movement is zero so there is no change.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q91",
        prompt = "91. A more comprehensive definition of biodiversity can be given as the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "richness, ecological and genetic variability of species.",
            "number of individuals of a species in a given area.",
            "diversity of plants and animals in a given area.",
            "number of individuals of a given animal species.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Biodiversity",
        explanation = "Biodiversity encompasses all three hierarchical levels of biological variation: species richness, genetic variability within species, and ecological (ecosystem) diversity.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q92",
        prompt = "92. At which stage of the population growth curve is the rate of natality and the rate of mortality are expected to be equal?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Lag phase", "Decline phase", "Log phase", "Stationary phase"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Population Ecology",
        explanation = "During the stationary phase, environmental resistance balances biotic potential so the birth rate (natality) equals the death rate (mortality), keeping population size roughly constant at carrying capacity.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q93",
        prompt = "93. Identify the correct statement about intra-specific competition? It is a competition",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "between individuals with different adaptation.",
            "for all types of requirements.",
            "of two species inhabiting the same ecological area.",
            "that leads to local extinction of the species.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Ecological Interactions",
        explanation = "Intraspecific competition occurs among individuals of the exact same species, who share identical ecological niches and therefore compete intensely for every shared requirement (food, water, light, mates, territory).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q94",
        prompt = "94. Why Drosophila melanogaster are considered ideal for genetic experiments? Because they",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "contain chromosomes with several genes.",
            "have the highest number of chromosomes.",
            "breed and keep in large numbers easily.",
            "complete their life cycle within one month.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Genetics Model Organisms",
        explanation = "Fruit flies (Drosophila melanogaster) are easy and inexpensive to culture in large numbers, have short life cycles (about 10–14 days), few chromosomes (4 pairs), and clear contrasting traits.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q95",
        prompt = "95. Which one of the following statements best describes the mechanisms by which meiosis brings about variation? Variation in meiosis is because of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "independent assortment and crossing over.",
            "frequent spontaneous mutations.",
            "variations in the content of the cytoplasm between the cells.",
            "reduction division that leads to haploid cell formation.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Meiosis & Genetic Variation",
        explanation = "Meiosis generates genetic recombination primarily via crossing over (exchange of chromatid segments during Prophase I) and independent assortment of homologous pairs during Metaphase I.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q96",
        prompt = "96. In the tropical regions, where there is higher temperature, which one of the following is most likely to take place in the C3 plant's? Rubisco binds with",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "CO₂ to produce glucose and water.",
            "O₂ to produce GP and phosphoglycolate.",
            "GP to produce lipid.",
            "H₂O to produce TP.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Photorespiration",
        explanation = "At high temperatures, stomata close to conserve water and RuBisCO affinity for O₂ rises relative to CO₂, causing photorespiration in C₃ plants: RuBisCO fixes O₂ with RuBP to yield one GP and one phosphoglycolate.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q97",
        prompt = "97. During the light-independent reactions of photosynthesis",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "glucose is directly produced from GP.",
            "RuBP reacts with CO₂ to directly form TP.",
            "some of the GP is used to regenerate RuBP.",
            "GP is reduced to TP by reduced NADP.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Calvin Cycle",
        explanation = "In the Calvin cycle, glycerate-3-phosphate (GP) is phosphorylated by ATP and reduced to triose phosphate (TP) using hydrogen/electrons from reduced NADP (NADPH). Most TP—not GP—is then recycled to regenerate RuBP.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q98",
        prompt = "98. The suitability of the structural arrangement of a chloroplast in relation to its function can be indicated by the fact that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "all pigments are floating around the solution of the stroma.",
            "all pigments in the photosystem are linked to the electron transport chain.",
            "carotenoids are used as a reaction center from which electrons are excited.",
            "the different pigments absorb the same wavelength of light.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Chloroplast Structure",
        explanation = "Photosystems embedded in the thylakoid membranes hold light-harvesting chlorophylls and carotenoids directly linked to electron carriers in the electron transport chain so excited electrons efficiently drive ATP and NADPH synthesis.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q99",
        prompt = "99. Which one of the following events occurs during the day time in the CAM photosynthetic pathway?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "CO₂ reacts with malate.",
            "The stomata open to allow CO₂.",
            "CO₂ enters into Calvin cycle.",
            "Oxaloacetate is formed.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "CAM Photosynthesis",
        explanation = "CAM plants fix CO₂ at night into malate while stomata are open. During the day, stomata close to prevent water loss while malate releases CO₂ internally to enter the Calvin cycle using sunlight-driven ATP and NADPH.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q100",
        prompt = "100. How many turns of the light independent reaction cycle are required to make one molecule of triose phosphate?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3", "2", "6", "4"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Calvin Cycle Stoichiometry",
        explanation = "Each turn of the Calvin cycle fixes 1 molecule of CO₂ (1 carbon atom). Since triose phosphate (G3P/TP) is a 3-carbon sugar phosphate, 3 turns of the cycle are required to net one molecule of triose phosphate (and 6 turns for one glucose).",
    ),
)
