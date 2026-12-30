package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Biology (Natural Science)
 * Subject Code: 06 | Booklet Code: 154 | Questions 1 – 50
 */
fun createEntrance2014NatBiologyPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_bio_q01",
        prompt = "1. Bacterial cell wall is unique due to its",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "chemical composition.",
            "freely permeability.",
            "selective permeability.",
            "mechanical support.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Bacteria & Cell Structure",
        explanation = "Unlike plant (cellulose) or fungal (chitin) cell walls, the bacterial cell wall has a unique chemical composition made of peptidoglycan (murein), a polymer of sugars cross-linked by short amino acid chains.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q02",
        prompt = "2. Which genus of bacteria oxidize hydrogen sulphide to sulphate and make sulphate ions available to be taken by plant roots from the soil?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Klebsiella", "Desulphovibrio", "Azotobacter", "Thiobacillus"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Sulphur Cycle & Microbes",
        explanation = "Chemoautotrophic sulphur bacteria of the genus Thiobacillus oxidize hydrogen sulphide (H₂S) and elemental sulphur into sulphate ions (SO₄²⁻), which plants absorb through their roots.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q03",
        prompt = "3. Which one of the following diseases is caused by food poisoning bacteria?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Candidiasis", "Salmonellosis", "Tuberculosis", "Pneumonia"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Microbial Diseases",
        explanation = "Salmonellosis is a common bacterial food poisoning illness caused by Salmonella species transmitted through contaminated food or water. Candidiasis is a fungal infection, while tuberculosis and pneumonia primarily affect the respiratory tract.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q04",
        prompt = "4. Which one of the following is correct concerning the reproductive cycles of viruses?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Both lytic and lysogenic life cycles release new viruses without the genetic alteration of the host cell.",
            "In lysogenic life cycle the DNA of the virus integrates with the host cell's DNA.",
            "Both lytic and lysogenic life cycles undergo the same life cycle but ending with different results.",
            "In lytic life cycle, viruses are released without killing the host cell.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Viruses",
        explanation = "During the lysogenic cycle, viral DNA integrates into the host cell's chromosome as a prophage and replicates alongside the host DNA without immediately destroying the host cell. In contrast, the lytic cycle ends with lysis (death) of the host cell.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q05",
        prompt = "5. Unlike free living cells, viruses are completely",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "pathogenic to a living cell.",
            "mutual to a living cell.",
            "parasitic to a living cell.",
            "harmful to a living cell.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Viruses",
        explanation = "Viruses are obligate intracellular parasites: they lack cellular machinery such as ribosomes and enzymes for metabolism, so they are completely parasitic on a living host cell to replicate.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q06",
        prompt = "6. Why are vaccines important? Because they help to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "trigger the immune system.",
            "kill pathogens.",
            "prevent functional diseases.",
            "heal wounds.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Immunity & Vaccines",
        explanation = "Vaccines introduce weakened, killed, or antigenic components of a pathogen to trigger the body's adaptive immune system, stimulating antibody production and immunological memory without causing severe disease.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q07",
        prompt = "7. Assume you wanted to demonstrate compatibility of blood groups. You took four test tubes labeled O, A, B, and AB based on the blood group that each test tube contains. Then you added unknown blood sample into each test tube and no agglutination was observed in each test tube. From this, you can conclude that the unknown blood sample was",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "blood group B.",
            "blood group O.",
            "blood group A.",
            "blood group AB.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Blood Groups & Compatibility",
        explanation = "Blood group O red blood cells carry neither A nor B surface antigens, making group O the universal donor. Therefore, adding blood group O cells to tubes containing blood groups O, A, B, or AB causes no antigen-antibody agglutination in any tube.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q08",
        prompt = "8. Which one of the following diseases increases the likelihood of contracting HIV?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Syphilis", "Chancroid", "Tuberculosis", "Gonorrhoea"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "STIs & HIV",
        explanation = "Chancroid (caused by Haemophilus ducreyi) produces open, bleeding genital ulcers that disrupt mucosal barriers and directly increase susceptibility to contracting HIV during exposure.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q09",
        prompt = "9. Even though pasteurization is a technique used to heat milk, beer and other foods, it cannot preserve food unspoiled for years because it",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "cannot kill pathogenic microorganisms.",
            "reduces the nutritional content of the food.",
            "is conducted in containers that are not properly sealed.",
            "uses mild temperature that kills most but not all bacteria.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Food Preservation",
        explanation = "Pasteurization uses mild heat (below boiling point) to destroy pathogenic microbes and reduce spoilage bacteria while preserving flavor and nutrients, rather than completely sterilizing heat-resistant spores.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q10",
        prompt = "10. Which one of the following statements is correct about the binomial nomenclature?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The genus name is written in full while the species name is abbreviated.",
            "Both genus and species names are capitalized and italicized when printed.",
            "The first letter of genus name is capitalized while the species name is written in small letters.",
            "The genus name is written in English while the species name is written in Latin.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Taxonomy & Nomenclature",
        explanation = "In Linnaeus's binomial nomenclature, the first letter of the genus name is capitalized, the specific epithet (species name) is written in lowercase, and both names are italicized in print (or underlined separately when handwritten).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q11",
        prompt = "11. During gas exchange between the alveoli and blood capillaries, oxygen is absorbed by the blood while carbon dioxide is removed. This opposite direction of gas exchange occurs due to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "difference in the concentration gradient of oxygen and carbon dioxide.",
            "difference in the molecular size of oxygen and carbon dioxide.",
            "thicker layer of the capillaries.",
            "the small surface area of the alveoli.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Respiration & Gas Exchange",
        explanation = "Gases move passively by diffusion down their concentration (partial pressure) gradients: O₂ is higher in the alveoli than in deoxygenated capillary blood, whereas CO₂ is higher in the blood than in the alveoli.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q12",
        prompt = "12. Identify the correct statement about the effect of exercise on breathing rate.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The vital capacity of the lungs decrease during heavy exercise.",
            "The tidal volume of air at rest is greater than the tidal volume of air during exercise.",
            "Fast and deep breathing are the result of demanding less oxygen.",
            "Exercise and getting fit makes the lungs efficient.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Respiration & Exercise",
        explanation = "Regular physical exercise strengthens respiratory muscles and improves oxygen uptake and gas exchange efficiency. During exercise, tidal volume and breathing rate both increase to supply more oxygen and expel CO₂.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q13",
        prompt = "13. The following is a list of functions of the components of blood.\n1. Transport of oxygen\n2. Fight against diseases\n3. Cause blood clotting\nWhich one of the following is a correct order of blood components responsible for the above functions respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "White blood cells, platelets, red blood cells",
            "Platelets, white blood cells, red blood cells",
            "Red blood cells, white blood cells, platelets",
            "Red blood cells, platelets, white blood cells",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Circulatory System",
        explanation = "Red blood cells contain haemoglobin to transport oxygen (1); white blood cells defend against pathogens (2); and platelets (thrombocytes) initiate blood clotting (3).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q14",
        prompt = "14. What is the cause of the back flow of blood into the atria from the ventricles? It could be damage of the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("aorta.", "pulmonary artery.", "pulmonary vein.", "valves."),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Human Heart",
        explanation = "Atrioventricular valves (tricuspid and bicuspid/mitral valves) close during ventricular contraction to prevent blood from flowing backward into the atria. Damage to these valves allows backflow.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q15",
        prompt = "15. The capillaries are blood vessels that have thin wall and large surface area since their function is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "transport of oxygenated blood.",
            "exchange of substances.",
            "to return blood to the heart.",
            "transport of deoxygenated blood.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Blood Vessels",
        explanation = "Capillaries have walls only one cell thick (endothelium) and form dense networks with a huge total surface area to facilitate rapid exchange of oxygen, nutrients, hormones, and wastes between blood and tissue fluid.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q16",
        prompt = "16. During image formation, light is refracted twice before it is focused on the retina. This phenomenon happens at the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "aqueous humour and lens.",
            "iris and lens.",
            "lens and vitrous humour.",
            "cornea and lens.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Sense Organs — Eye",
        explanation = "Light entering the eye undergoes initial major refraction at the curved transparent cornea and is then finely focused onto the retina by the crystalline lens.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q17",
        prompt = "17. Three students designed the following experimental settings to understand the actual taste of a food.\nStudent 1: Blind folded two students, one of them tightly holding the nose while the other without holding the nose and tasting the food.\nStudent 2: Blind folded one student and the other left with open eyes, both holding their nose tightly while tasting the food.\nStudent 3: None of the participants blind folded and only one of them holding her nose tightly while tasting the food.\nStudent 4: None of the participants blind folded and both of them taste the food without holding the nose.\nWhich student designed the most appropriate experiment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Student 1", "Student 2", "Student 4", "Student 3"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Taste & Experimental Design",
        explanation = "To test pure taste without visual or olfactory cues, both participants must be blindfolded (controlling sight), while one blocks smell by holding the nose and the other serves as a control with an open nose.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q18",
        prompt = "18. Short sightedness is corrected by a concave lens because the problem arises due to a",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "weak eye lens that converges light slightly.",
            "powerful eye lens that diverges light.",
            "weak eye lens that diverges light.",
            "strong eye lens that converges light too soon.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Eye Defects",
        explanation = "In myopia (short-sightedness), an overly strong lens or elongated eyeball causes light rays to converge in front of the retina. A diverging (concave) lens spreads light slightly so it focuses accurately on the retina.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q19",
        prompt = "19. A patient exhibited symptoms of weight loss, sweating, and irritability and the doctor suspected an endocrine malfunction that can be related to the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("pancreas.", "adrenal gland.", "thyroid gland.", "gonads."),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Endocrine System",
        explanation = "Over-secretion of thyroxine (hyperthyroidism) elevates basal metabolic rate, producing weight loss, excessive sweating, heat intolerance, rapid heartbeat, and irritability.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q20",
        prompt = "20. Secretions of endocrine glands require receptors on cell membrane to be picked by their targets while exocrine secretions do not. This is because",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "exocrine glands secrete hormone directly to the blood stream.",
            "endocrine glands are ductless.",
            "exocrine glands are controlled by the nervous system.",
            "endocrine glands produce protein-based hormones.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Endocrine vs Exocrine Glands",
        explanation = "Endocrine glands are ductless and release hormones directly into the bloodstream to travel throughout the body, so target organs must possess specific receptors to recognize and respond to those hormones. Exocrine glands deliver secretions directly via ducts.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q21",
        prompt = "21. Which of the following diseases is caused by a DNA virus?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Cold sore", "AIDS", "Swine flu", "Corona"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Viruses",
        explanation = "Cold sores are caused by Herpes simplex virus (HSV-1), a double-stranded DNA virus. HIV (AIDS), Influenza (Swine flu), and Coronavirus are RNA viruses.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q22",
        prompt = "22. Currently, natural resources are being depleted at increasing rate and waste materials are accumulated and discharged freely into water bodies. What is the best strategy to overcome these problems?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Decomposition", "Succession", "Fossilization", "Recycling"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Conservation",
        explanation = "Recycling converts waste materials back into usable products, simultaneously conserving finite raw resources and reducing waste pollution discharged into ecosystems.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q23",
        prompt = "23. Which stage of the nitrogen cycle needs the role of Rhizobium?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Decomposition", "Denitrification", "Nitrogen fixation", "Nitrification"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Nitrogen Cycle",
        explanation = "Rhizobium bacteria live symbiotically inside root nodules of legumes and perform biological nitrogen fixation, converting atmospheric N₂ gas into ammonia/ammonium ions.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q24",
        prompt = "24. A key aspect in the process of recovery of an ecosystem through succession is that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "pioneer species always make the environment better.",
            "higher organisms colonize the environment first.",
            "a climax community of lichens and mosses is established at the end.",
            "pioneer species always tend to be lower animals.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ecological Succession",
        explanation = "During ecological succession, pioneer species (such as lichens and mosses) weather rock and add organic matter, improving soil depth, moisture, and nutrient availability so more complex communities can establish.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q25",
        prompt = "25. What are the common plants of the boreal forest?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Deciduous trees", "Conifers", "Mosses", "Epiphytes"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Biomes",
        explanation = "The boreal forest (taiga) is dominated by evergreen conifers such as pine, spruce, and fir, whose needle-like leaves and conical shapes withstand cold winters and heavy snow.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q26",
        prompt = "26. Which one of the following may NOT be regulated by a plant hormone?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Seed dispersal", "Cell division", "Cell elongation", "Fruit ripening"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Plant Hormones",
        explanation = "Seed dispersal relies on external physical or biological agents (wind, water, animals, explosive pods) rather than direct plant hormone control. Cytokinins regulate cell division, auxins/gibberellins regulate elongation, and ethylene regulates fruit ripening.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q27",
        prompt = "27. Bushing of a plant results from",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "cancellation of the positive effect of apical dominance.",
            "removal of the inhibitory effect of auxin.",
            "decreased production of auxin by side shoots.",
            "increased production of auxin by the main shoot.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Apical Dominance",
        explanation = "Pruning the apical bud removes the source of auxin that inhibits lateral bud growth (apical dominance). Once this inhibitory auxin is removed, side shoots sprout vigorously, causing the plant to become bushy.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q28",
        prompt = "28. Actions such as protection of individual species, reduction of pollution, and reduction of deforestation can collectively be taken as methods of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "agricultural expansion.",
            "biodiversity conservation.",
            "fighting global warming.",
            "fighting soil erosion.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Biodiversity Conservation",
        explanation = "Protecting endangered species, curbing habitat destruction (deforestation), and limiting environmental pollution directly preserve genetic, species, and ecosystem diversity—collectively biodiversity conservation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q29",
        prompt = "29. Which one of the following plants is NOT endemic to Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Mango", "Zigba", "Noug", "Enset"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ethiopian Biodiversity",
        explanation = "Enset, Noug (Guizotia abyssinica), and Zigba are indigenous/native Ethiopian plant genetic resources highlighted in the curriculum, whereas Mango (Mangifera indica) originated in South Asia.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q30",
        prompt = "30. Which one of the following national parks is characterized by the presence of wildlife such as elephant, lion, cheetah and giraffe?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Bale mountains national park",
            "Awash national park",
            "Mago national park",
            "Simien mountains national park",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethiopian National Parks",
        explanation = "Mago National Park in southern Ethiopia contains savanna habitats supporting elephants, lions, cheetahs, buffaloes, and giraffes. Simien and Bale are highland parks known for Walia ibex, Mountain nyala, and Ethiopian wolves.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q31",
        prompt = "31. In kingdom animalia, which phylum poisons its prey by tentacles that contain stinging cells?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Nematoda", "Coelenterata", "Annelida", "Porifera"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Animal Kingdom",
        explanation = "Members of phylum Coelenterata (Cnidaria), such as Hydra, jellyfish, and sea anemones, possess specialized stinging cells (cnidocytes/nematocysts) on their tentacles to paralyze prey.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q32",
        prompt = "32. Mosses are grouped under division bryophyta because they",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "lack true root system and vascular tissue.",
            "have true leaves, stems and roots.",
            "have flat and broad leaves.",
            "are evergreen and photosynthesize all year round.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Plant Classification",
        explanation = "Bryophytes (mosses and liverworts) are non-vascular land plants: they lack xylem and phloem as well as true roots, stems, and leaves, anchoring instead via rhizoids.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q33",
        prompt = "33. If you are asked to draw a pyramid of biomass of an aquatic habitat that contains zooplanktons, herrings, sea lions and phytoplankton, which organisms should be placed at the top of the pyramid?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Phytoplankton", "Zooplanktons", "Herrings", "Sea lions"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Food Chains & Pyramids",
        explanation = "In the aquatic food chain Phytoplankton → Zooplankton → Herrings → Sea lions, sea lions occupy the highest trophic level (tertiary consumers) at the top of the pyramid.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q34",
        prompt = "34. Which one of the following is an adaptation to reduce water loss in plants? Having",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a single layered epidermis in leaves",
            "thin broad leaves",
            "large and wide stomata",
            "leaves covered with waxy cuticle",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Plant Adaptations",
        explanation = "A thick waterproof waxy cuticle covering the leaf epidermis reduces cuticular transpiration, conserving water especially in arid habitats.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q35",
        prompt = "35. Why are arctic animals such as seals, walruses and whales large in body size? To",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "reduce heat loss",
            "move in the water bodies easily",
            "capture their prey without challenges",
            "increase their surface area",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Thermoregulation & Surface-to-Volume Ratio",
        explanation = "Larger animals have a smaller surface-area-to-volume ratio, minimizing the rate at which body heat escapes to freezing arctic air or water (Bergmann's rule).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q36",
        prompt = "36. The institute of biodiversity conservation is one of the biological research institutes of Ethiopia attempting to conserve the genetic resources of the country. As such, the institute's major research efforts focus on all of the following EXCEPT",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "microorganism conservation.",
            "animal conservation.",
            "soil conservation.",
            "plant conservation.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Research Institutes in Ethiopia",
        explanation = "The Ethiopian Biodiversity Institute (formerly IBC) conserves living biological genetic resources—plants, animals, and microorganisms—rather than abiotic soil engineering.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q37",
        prompt = "37. The importance of stains in microscopic investigations is explained by their effect in",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "increasing resolution.",
            "creating contrast.",
            "increasing magnification.",
            "decreasing air bubbles.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Microscopy",
        explanation = "Biological stains bind selectively to specific cellular organelles or cell walls, absorbing light to create contrast between transparent structures under a light microscope.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q38",
        prompt = "38. One of the following problems can occur if the liver does NOT properly carry out its digestive functions.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Increased alkalinity of the intestine",
            "Incomplete digestion of polysaccharides",
            "Partial absorption of digested foods",
            "Partial digestion of fats",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Human Digestion",
        explanation = "The liver produces bile, which emulsifies large fat globules into tiny droplets to increase surface area for pancreatic lipase. Without adequate bile, fat digestion is incomplete (partial).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q39",
        prompt = "39. Which of the following is the correct order of food substance, enzyme, and breakdown product of the digestive process in the stomach respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Starch, lipase, glucose",
            "Fat, trypsin, glycerol",
            "Protein, pepsin, amino acid",
            "Lipid, amylase, fatty acid",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Enzymatic Digestion",
        explanation = "In the acidic stomach, gastric pepsin initiates protein digestion (producing peptides/amino acids). Lipase digests lipids, trypsin acts in the small intestine, and amylase digests starch.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q40",
        prompt = "40. Assume you are trying to demonstrate breathing movements using artificial lung and you pulled down the rubber sheet. This action of pulling represents which step of the actual breathing process?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Exhalation and contraction of the diaphragm",
            "Inhalation and relaxation of the diaphragm",
            "Inhalation and contraction of the diaphragm",
            "Exhalation and relaxation of the diaphragm",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Breathing Mechanism",
        explanation = "Pulling down the rubber sheet flattens it, mimicking contraction and downward movement of the diaphragm. This increases thoracic volume, lowers internal pressure below atmospheric pressure, and draws air in (inhalation).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q41",
        prompt = "41. When three fatty acid molecules and a glycerol molecule undergo condensation reaction, they form",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "peptide bond and protein.",
            "ester bond and triglyceride.",
            "glycosidic bond and polysaccharide.",
            "phosphate bond and phospholipid.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Biochemistry — Lipids",
        explanation = "Condensation between one glycerol molecule and three fatty acids removes three water molecules, forming three ester bonds to yield a triglyceride molecule.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q42",
        prompt = "42. In water, phospholipids become organized into a bilayer. In this configuration, which part of the bilayer faces towards the water?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Hydrocarbon tail",
            "Fatty acid tail",
            "Phosphate head",
            "Glycerol head",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Cell Membrane Structure",
        explanation = "Phospholipids have hydrophilic (polar) phosphate heads that orient outward toward aqueous environments and hydrophobic fatty acid tails that point inward away from water.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q43",
        prompt = "43. Four students wanted to conduct chemical tests on unknown food particles and used the following chemicals and materials.\nStudent A: Test tubes and biuret solution\nStudent B: Test tubes, ethanol, water, filter paper\nStudent C: Test tubes, benedict's solution, water bath\nStudent D: Test tubes and iodine solution\nWhich of the above students planed a test for lipids?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Student B", "Student D", "Student C", "Student A"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Biochemical Food Tests",
        explanation = "Student B uses ethanol and water (the emulsion test) and filter paper (grease-spot test), both standard tests for lipids. Biuret tests proteins, Benedict's tests reducing sugars, and iodine tests starch.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q44",
        prompt = "44. Niacin is used to make the coenzyme",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("FAD.", "ADP.", "NAD.", "AMP."),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Coenzymes & Vitamins",
        explanation = "Vitamin B₃ (niacin / nicotinic acid) is the precursor used by cells to synthesize Nicotinamide Adenine Dinucleotide (NAD), a vital hydrogen carrier in respiration.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q45",
        prompt = "45. The following are reaction types catalyzed by different classes of enzymes.\n1. Transferring hydrogen and oxygen atoms\n2. Changing of the molecular form of the substrate\n3. Joining of two molecules by the formation of new bonds\nWhich classes of enzymes catalyze the above reactions according to their consecutive order?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Transferases, hydrolases, lyases",
            "Oxidoreductases, isomerases, ligases",
            "Oxidoreductases, hydrolases, lyases",
            "Transferases, isomerases, ligases",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Enzyme Classification",
        explanation = "Oxidoreductases catalyze redox reactions transferring hydrogen, oxygen, or electrons (1); isomerases rearrange atoms within a molecule to change its isomeric form (2); and ligases join two molecules with new covalent bonds using ATP (3).",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q46",
        prompt = "46. The hydrogen ions that used to turn the rotor of ATP synthase come from",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "phosphorylation of ADP.",
            "oxidation of NADH and FADH₂.",
            "hydrolysis of ATP.",
            "reduction of NADH and FADH₂.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Cellular Respiration",
        explanation = "Oxidation of reduced coenzymes NADH and FADH₂ delivers electrons and protons to the inner mitochondrial electron transport chain, pumping H⁺ ions into the intermembrane space to drive chemiosmosis through ATP synthase.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q47",
        prompt = "47. What triggers fermentation during exercise?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Shortage of oxygen",
            "Over activity of respiratory enzymes",
            "Production of ATP beyond the cells demand",
            "Presence of excess glucose",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Anaerobic Respiration",
        explanation = "During intense muscle activity when oxygen delivery cannot keep pace with ATP demand, the shortage of oxygen halts oxidative phosphorylation and triggers lactic acid fermentation so glycolysis can continue regenerating NAD⁺.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q48",
        prompt = "48. Which of the following processes explains lactate production during anaerobic respiration in animal cells?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Oxidation of pyruvate",
            "Decarboxylation of pyruvate",
            "Phosphorylation of pyruvate",
            "Reduction of pyruvate",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Fermentation",
        explanation = "In animal cells, pyruvate accepts hydrogen (electrons) from reduced NAD (NADH), reducing pyruvate into lactate while regenerating oxidized NAD⁺ for glycolysis.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q49",
        prompt = "49. Which one of the following descriptions holds true for the link reaction of respiration?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Pyruvate reacts with coenzyme A to form acetyl coenzyme A.",
            "Glucose is converted to pyruvate through a chain of reactions.",
            "Hydrogen ion and ATP are synthesized.",
            "Reduced NAD and reduced FAD are produced.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Cellular Respiration",
        explanation = "In the link reaction inside the mitochondrial matrix, each 3-carbon pyruvate undergoes oxidative decarboxylation (releasing CO₂ and reducing NAD⁺) and combines with coenzyme A to produce 2-carbon acetyl coenzyme A.",
    ),
    ExamQuestion(
        id = "ee2014_nat_bio_q50",
        prompt = "50. Which one of the following is the neo-Darwinian idea of evolution? Evolutionary changes occur due to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "inheritance of acquired characteristics.",
            "natural selection through genetics and behavior.",
            "use and disuse of anatomical structures.",
            "competitions between living organisms.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Evolutionary Theories",
        explanation = "Neo-Darwinism (the modern evolutionary synthesis) integrates Darwin's theory of natural selection with Mendelian and molecular genetics, explaining how favorable alleles and behaviors spread across populations.",
    ),
)
