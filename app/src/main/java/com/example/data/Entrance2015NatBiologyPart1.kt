package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val BIO_2015_CONTEXT =
    "ESSLCE Hamlie 2015 E.C. (July 2023) — Biology (Natural Science) | Subject Code: 06 | Booklet Code: 480"

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Biology (Natural Science) Part 1 (Q1 – Q50)
 * Subject Code: 06 | Booklet Code: 480
 */
fun createEntrance2015NatBiologyPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_bio_q01",
        prompt = "1. Which one of the following sentences is correct about the activities of the heart?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The noise of heartbeat one hears through a stethoscope is the sound of valves.",
            "As the heart beats blood travels through the arteries with a uniform pressure.",
            "Diastole is when the heart muscles contract and force the blood out.",
            "Systole is when the heart muscles relax and it fills with blood.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = BIO_2015_CONTEXT,
        topicTag = "Human Circulatory System",
        explanation = "The characteristic 'lub-dub' heart sounds heard via stethoscope are caused by the snapping shut of the atrioventricular and semilunar heart valves.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q02",
        prompt = "2. During culturing micro-organisms, all of the following activities are important EXCEPT",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "tilting the lid of the Petri dish during inoculation.",
            "adding distilled water to a sterilized agar.",
            "sterilizing the inoculating loops.",
            "transferring target micro-organisms into an agar medium.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Microbiology Techniques",
        explanation = "Adding water after agar has already been sterilized dilutes the gel and risks introducing contamination; all other steps are standard aseptic culturing procedures.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q03",
        prompt = "3. Which one of the following diseases can be caused by more than one type of microorganisms?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Cholera", "Gastroenteritis", "Typhoid", "Tuberculosis"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Infectious Diseases",
        explanation = "Gastroenteritis can result from viruses (rotavirus, norovirus), bacteria (Salmonella, E. coli), or protozoa, whereas cholera, typhoid, and tuberculosis each have a single specific bacterial cause.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q04",
        prompt = "4. Which one of the following diseases is correctly explained with its causes or symptoms?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Syphilis is caused by Neisseria gonorrhoeae.",
            "Gonorrhoea has a burning sensation symptom while urinating.",
            "Gonorrhoea is caused by Treponema pallidum.",
            "Syphilis has sore ulceration on the genitals as a symptom.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Sexually Transmitted Infections",
        explanation = "Gonorrhoea is caused by Neisseria gonorrhoeae and produces a characteristic burning pain during urination (dysuria) and discharge. Syphilis is caused by Treponema pallidum.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q05",
        prompt = "5. The names of which two taxa are used in binomial nomenclature?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The two lowest units of classification",
            "The two middle units of classification",
            "The highest and the lowest unit of classification",
            "The two highest units of classification",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Taxonomy & Nomenclature",
        explanation = "Linnaean binomial nomenclature uses the two lowest principal taxonomic ranks: Genus and species (e.g., Homo sapiens).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q06",
        prompt = "6. In a dihybrid self-crossing of a plant with genotype DdCc, 3600 offspring were produced. How many of the offspring will have the ddcc genotype?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("300", "450", "150", "225"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Mendelian Genetics",
        explanation = "In DdCc × DdCc, the homozygous recessive ddcc genotype appears in 1/16 of offspring: 3600 × (1/16) = 225.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q07",
        prompt = "7. Identify the correct statement regarding translation in eukaryotic cells. The",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "helicase enzyme begins to unwind a section of DNA.",
            "polymerase assembles free RNA nucleotides into a chain.",
            "first two codons of the mRNA enter the ribosome.",
            "RNA polymerase moves along the antisense strand.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Protein Synthesis & Translation",
        explanation = "During translation initiation, the mRNA attaches to the small ribosomal subunit so the first two codons align inside the P and A sites for tRNA decoding; the other choices describe DNA replication or transcription.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q08",
        prompt = "8. Which of the following sentences explains how crossing over brings variation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In meiosis I, there is splitting up of pairs of homologous chromosomes and line up.",
            "In meiosis I, there is exchange of a section of DNA between chromatids.",
            "In meiosis II, homologous chromosomes align themselves independent of other pairs.",
            "In meiosis II, chromatids from each chromosome are separated at random.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Meiosis & Genetic Variation",
        explanation = "During prophase I of meiosis I, non-sister chromatids of homologous chromosomes synapse and exchange DNA segments (crossing over), creating new allele combinations.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q09",
        prompt = "9. Consider the following model of DNA replication. Which one of the following is true about A, B and C?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A and B are identical with each other but not with C.",
            "C is not identical with A and B.",
            "B and C are not identical with each other.",
            "A, B and C are identical with each other.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_bio_q09_dna",
        topicTag = "DNA Replication",
        explanation = "Semi-conservative replication of parent DNA helix C produces two daughter DNA helices (A and B) whose base sequences are identical to each other and to the original parent molecule C.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q10",
        prompt = "10. What is the central role of tRNA in translation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Carrying genetic information from DNA in the nucleus to ribosomes",
            "Recognizing the codon of mRNA and bring the correct amino acid to the ribosomes",
            "Acting as a template for converting a genetic code into amino acid sequence",
            "Assembling the amino acid into a polypeptide chain",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Molecular Genetics & tRNA",
        explanation = "Transfer RNA (tRNA) uses its anticodon to base-pair with complementary mRNA codons and delivers the corresponding specific amino acid to the growing polypeptide on the ribosome.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q11",
        prompt = "11. Which one of the following sentences explains the traditional use of biotechnology? Production of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "insulin using transgenic bacteria",
            "dairy products at household level",
            "myco-proteins under a laboratory",
            "vinegar using industrial fermenter",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Biotechnology",
        explanation = "Making household fermented dairy products (yoghurt, cheese, ergo) using naturally occurring microbes is an ancient traditional biotechnology practice, unlike transgenic insulin or controlled industrial fermenters.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q12",
        prompt = "12. Consider the following diagram demonstrating the pyramid of energy. Which of the following is INCORRECT about the above pyramid of energy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The organisms of each trophic level use large proportion of the energy to build their body.",
            "The organisms of the first trophic level convert light energy into chemical energy.",
            "The energy lost as heat to the surrounding in each trophic level is insignificant.",
            "The amount of energy transferred through the trophic levels drops with each step up of the pyramid.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        diagramId = "e2015_bio_q12_pyramid",
        topicTag = "Ecosystems & Energy Flow",
        explanation = "Roughly 90% of energy is lost at every trophic transfer—chiefly as metabolic heat during respiration—so heat loss is huge, not insignificant.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q13",
        prompt = "13. Which one of the following sentences is correct about mitosis? It",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is the division of sex cells resulting in identical daughter cells.",
            "produces four different daughter cells from a single cell.",
            "is the division of somatic cells to make identical daughter cells.",
            "produces half number of chromosomes from the original cell.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Cell Division & Mitosis",
        explanation = "Mitosis divides body (somatic) cells to produce two genetically identical diploid daughter cells for growth and tissue repair.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q14",
        prompt = "14. A cross between pea plants having heterozygous genotype (Rr) has been made. Which of the following is correct about the offspring according to the Mendelian inheritance? The genotypic probability of getting",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Rr is 25%.", "Rr is 75%.", "RR is 50%.", "rr is 25%."),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Monohybrid Inheritance",
        explanation = "Crossing Rr × Rr yields genotypic ratios of 25% RR (1/4), 50% Rr (2/4), and 25% rr (1/4).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q15",
        prompt = "15. Which one of the following is correct about DNA? It is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "smaller molecule and coding for only protein.",
            "made of phosphate, sugar and bases.",
            "a single stranded molecule.",
            "less stable and degrades quickly.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Nucleic Acids",
        explanation = "DNA is a double-stranded polymer of nucleotides, each consisting of a phosphate group, a deoxyribose sugar, and a nitrogenous base (A, T, C, or G).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q16",
        prompt = "16. Which one of the following phyla is characterized by a flexible cartilaginous rod-like structure, that runs along the dorsal side of the body?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Phylum Mollusca",
            "Phylum Chordata",
            "Phylum Annelida",
            "Phylum Arthropoda",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Animal Classification",
        explanation = "The notochord is a flexible dorsal supporting rod present at some developmental stage in all members of Phylum Chordata.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q17",
        prompt = "17. Which one of the following groups of organisms is correctly matched with its phylum?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Starfish - Phylum Echinodermata",
            "Fish - Phylum Arthropoda",
            "Snail - Phylum Annelida",
            "Earthworm - Phylum Mollusca",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Animal Phyla",
        explanation = "Starfish have pentaradial symmetry and spiny skin belonging to Phylum Echinodermata (fish are Chordata, snails are Mollusca, earthworms are Annelida).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q18",
        prompt = "18. Which one of the following events happens during carbon cycle? Carbon dioxide is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "transferred from plants to animals by their feeding relationship.",
            "absorbed from air when microbes decompose plants and animals.",
            "removed from the air by animals during respiration.",
            "returned into the air by plants during photosynthesis.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Biogeochemical Cycles",
        explanation = "Carbon fixed by autotrophs moves into animals via food chains (feeding), while respiration and microbial decomposition return CO₂ to the air and photosynthesis removes it.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q19",
        prompt = "19. Which one of the following is NOT the function of the liver?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Controlling cholesterol",
            "Storing glycogen",
            "Monosaccharide metabolism",
            "Bile formation",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Human Digestive System & Liver",
        explanation = "The liver produces bile, stores excess glucose as glycogen, and regulates blood cholesterol, whereas general monosaccharide catabolism (cellular respiration) happens across all body cells.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q20",
        prompt = "20. A zoologist studied 5 vertebrate species (spA, spB, spC, spD & spE) and described their features as follows:\nspA: Smooth moist skin; pass parts of their lives in water and on land\nspB: Streamlined bodies with scales; gills for gaseous exchange\nspC: Feathers over the body and scales on legs; endothermic; horny beak\nspD: Dry skin with scales; ectothermic; lungs for respiration\nspE: Mammary glands; endothermic; higher internal body temperature\nBased on the features listed above, spA, spB, spC, spD and spE can be classified under the vertebrate classes, respectively:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Amphibia, Reptilia, Aves, Mammalia, and Pisces.",
            "Pisces, Aves, Reptilia, Mammalia, and Amphibia.",
            "Pisces, Amphibia, Aves, Reptilia, and Mammalia.",
            "Amphibia, Pisces, Aves, Reptilia, and Mammalia.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vertebrate Classes",
        explanation = "spA = Amphibia (moist skin, dual life); spB = Pisces (gills, scales); spC = Aves (feathers, beak); spD = Reptilia (dry scaly skin, lungs); spE = Mammalia (mammary glands).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q21",
        prompt = "21. Which of the following plant adaptation mechanisms helps cactus to adapt in the desert environment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Spreading its seeds in wider areas",
            "Increasing number of stomata in its leaves",
            "Having broad leaves",
            "Storing water in its tissue",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Plant Adaptations (Xerophytes)",
        explanation = "Cacti are xerophytic succulents adapted to arid deserts by storing water in fleshy stems, reducing leaves to spines, and using a thick waxy cuticle.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q22",
        prompt = "22. What is the function of dermis of the skin? It",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "acts as protection against heat loss.",
            "protects the entry of pathogens into the body.",
            "forms a waterproof around the body tissue.",
            "contains blood vessels and sweat glands.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Integumentary System & Thermoregulation",
        explanation = "The inner dermis layer houses capillaries, sweat glands, hair follicles, and sensory receptors; the outer epidermis waterproofs and blocks pathogens, while subcutaneous fat insulates.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q23",
        prompt = "23. Children who play by spinning round and round fast, when they stop, they feel dizzy. Why?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The otoliths round in the same direction with the head.",
            "The optic nerves reports that the children are still moving.",
            "The fluid in their semicircular canals keeps on moving after they stop.",
            "The sensory hairs vibrate highly in response to movement of their body.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sense Organs & Equilibrium",
        explanation = "Due to inertia, endolymph fluid inside the semicircular canals keeps swirling briefly after the head stops spinning, continuing to deflect sensory hair cells and triggering dizziness.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q24",
        prompt = "24. When does menstruation start in women with no obvious reproductive health problem? It happens when",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the fertilized ovum reaches the uterus and attaches into the thick, spongy lining.",
            "the FSH stimulates the development of a follicle in the ovary and the egg ripens.",
            "pregnancy occurs and the embryo obtains nourishment and oxygen.",
            "thick spongy lining of the uterus detaches in the absence of pregnancy.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Human Reproduction",
        explanation = "If fertilization does not occur, progesterone falls and the thickened uterine endometrium breaks down and sheds during menstruation.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q25",
        prompt = "25. Which one of the following sentences is correctly matched with the function of kidney structures?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Bowman's capsule - acts as a filter to produce urine",
            "Cortex - monitors the osmotic pressure of the blood",
            "Glomerulus - concentrates urine and conserves water",
            "Loop of Henle - involved in ultrafiltration",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Excretory System & Nephron",
        explanation = "The renal corpuscle (glomerulus + Bowman's capsule) performs ultrafiltration to initiate urine formation; the Loop of Henle concentrates urine and osmoreceptors reside in the hypothalamus.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q26",
        prompt = "26. Which of the following temperature controlling mechanisms in homoiotherms is categorized into behavioral method?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Sweating when the temperature increases",
            "Constriction of capillaries when the temperature falls",
            "Shivering as a result of drop in temperature",
            "Seeking shade when the temperature rises",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Homeostasis & Thermoregulation",
        explanation = "Moving into shade is a voluntary behavioral response, whereas sweating, vasoconstriction, and shivering are involuntary physiological responses.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q27",
        prompt = "27. Industries in the medicine sector use glucose oxidase in clinistix strips for",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "restoring blood supply to area of heart muscle.",
            "detecting toxic metabolites in the blood.",
            "easy diagnosis of diabetes by examining a urine sample.",
            "reducing the viscosity of mucus.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Industrial Enzymes & Biosensors",
        explanation = "Clinistix test strips use immobilized glucose oxidase (with peroxidase) to change color when urine contains glucose, providing fast diabetes screening.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q28",
        prompt = "28. In the systematic naming of enzymes, assume an enzyme is designated as EC 3.4.11.1. Which of the following correctly describes this enzyme?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "11 - gives a sub-subclass to which the enzyme belongs.",
            "1 - a reference of Enzyme Commission.",
            "4 - shows to which main class the enzyme belongs.",
            "3 - indicates a subclass to which the enzyme belongs.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Enzyme Classification",
        explanation = "In EC 3.4.11.1: 3 = main class (hydrolase), 4 = subclass, 11 = sub-subclass, and 1 = specific enzyme serial number.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q29",
        prompt = "29. Which one of the following sentences explains the lock-and-key model of enzyme action? The",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "attached substrate-enzyme complex enters into a transition state.",
            "model explains enzyme inhibition in a complete manner.",
            "shape of the substrate is complementary to the active site.",
            "attachment of substrate to an enzyme produces a conformational change.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Enzyme Models",
        explanation = "Fischer's lock-and-key model proposes that the rigid enzyme active site has a fixed 3D geometry strictly complementary to its specific substrate (option D describes induced fit).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q30",
        prompt = "30. Which one of the following sentences is correct about apo-enzymes? They are",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "cofactors that give an enzyme its catalytic activity.",
            "proteins that combine with cofactors to form active enzymes.",
            "organic molecules and many are derived from vitamins.",
            "inorganic molecules that bind loosely with the cofactors.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Enzymes & Cofactors",
        explanation = "An apoenzyme is the inactive protein portion of a conjugated enzyme that becomes catalytically active (a holoenzyme) upon binding its cofactor or coenzyme.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q31",
        prompt = "31. How does a competitive inhibitor affect an enzyme catalyzed reaction? By",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "denaturing the active site of the enzyme",
            "producing conformational change of the enzyme",
            "binding to the allosteric site of the enzyme",
            "blocking the active site of the enzyme",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Enzyme Inhibition",
        explanation = "A competitive inhibitor structurally resembles the substrate and binds directly to the enzyme's active site, temporarily blocking substrate binding.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q32",
        prompt = "32. Which one of the following leaf structures is correctly matched with its function?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Palisade mesophyll - the main photosynthetic tissue of the leaf",
            "Waxy cuticle - controls the entry of carbon dioxide into the leaf",
            "Guard cells - have lots of air space and gas exchange area of the leaf",
            "Spongy mesophyll - helps to prevent water loss from the leaf",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Plant Anatomy & Photosynthesis",
        explanation = "Columnar palisade mesophyll cells lie just below the upper epidermis and are packed with chloroplasts, performing most leaf photosynthesis.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q33",
        prompt = "33. Which one of the following statements correctly describes the movement of materials in plants?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Passive transport can take place in the phloem.",
            "The transport of organic materials is due to transpiration.",
            "Water is transported in dead tissue.",
            "Active transport can take place in the xylem.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Plant Transport",
        explanation = "Water and mineral ions ascend through xylem vessels and tracheids, which are hollow dead cells lacking cytoplasm; sugar translocation in living phloem involves active loading.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q34",
        prompt = "34. What will happen if an agriculture extension worker injects gibberellins into a dwarf plant? The",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "leaves will fall.",
            "stem will grow.",
            "roots will elongate.",
            "side shoots will grow fast.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Plant Hormones",
        explanation = "Gibberellins strongly stimulate stem internode elongation and can reverse genetic dwarfism in plants.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q35",
        prompt = "35. A biologist collected two types of seeds (SA and SB) from the field and sowed them in moist soils enriched with nutrients. Then, he recorded his observations as follows:\nSA:\n• The seedling of this seed emerged from the soil curved while pushing up through the soil.\n• The hypocotyl straightened and carried the cotyledons and plumule above the soil surface.\nSB:\n• The plumule of the seedling pushed its way out of the soil, while the cotyledon remained underground.\n• Unlike what occurred during the germination of SA, the plumule of this seed did not form a hook.\nWhich one of the following is correct about the observations of the biologist?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Both SA and SB are of monocots.",
            "SA is of a monocot, while SB is of a dicot.",
            "Both SA and SB are of dicots.",
            "SA is of a dicot, while SB is of a monocot.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Seed Germination",
        explanation = "SA shows epigeal germination with a protective hypocotyl hook typical of many dicots (e.g., beans), whereas SB shows hypogeal germination with the cotyledon underground as in monocots (e.g., maize).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q36",
        prompt = "36. Which one of the following sentences correctly describes the properties of water? It",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "contracts when it freezes and ice acts as an insulator.",
            "takes low energy to change into vapor.",
            "allows all light wavelengths to pass through its various depths.",
            "requires high amount of energy to heat up.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Biochemistry & Properties of Water",
        explanation = "Extensive hydrogen bonding gives liquid water a very high specific heat capacity, buffering living organisms and aquatic habitats against rapid temperature swings.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q37",
        prompt = "37. An organic molecule which is an important part of structure of chromosome is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("amino acid.", "glycogen.", "amylose.", "triglyceride."),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Chromosome Structure",
        explanation = "Eukaryotic chromosomes consist of DNA wrapped tightly around histone proteins, which are built from amino acids (glycogen, amylose, and triglycerides are energy-storage molecules).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q38",
        prompt = "38. In animal cells, glycogen is hydrolyzed quickly to release glucose for respiration. This is due to the presence of several",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "microfibrils in its side chain.",
            "α-1,6-glycosidic bonds.",
            "β-1,4-glycosidic bonds.",
            "enzymes that hydrolyse it easily.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Carbohydrates & Polysaccharides",
        explanation = "Frequent α-1,6-glycosidic branch points give glycogen dozens of terminal glucose ends where glycogen phosphorylase can cleave glucose units rapidly and simultaneously.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q39",
        prompt = "39. A student has conducted an experiment using different enzymes to assess the enhancement of reaction rates under different conditions. She represents her results in a table. Which one of the following is an acceptable conclusion of the experiment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Enzyme 'X' could have enhanced the rate better at temperature slightly higher than 37°C.",
            "Enzyme 'M' cannot enhance the rate of reaction further if the temperature exceeds 30°C.",
            "The rate enhancement for enzymes 'Z' is less because it didn't use a cofactor.",
            "As temperature increases the rate of chemical reaction decreases.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = "Enzyme Rate Enhancement Experiment:\n" +
            "Enzyme X | Cofactor: Zn²⁺ | Rate enhancement: 1.4×10¹⁷ | Optimum temp: 37°C\n" +
            "Enzyme Y | Cofactor: Cu²⁺ | Rate enhancement: 7.7×10⁶ | Optimum temp: 45°C\n" +
            "Enzyme Z | Cofactor: No cofactor | Rate enhancement: 4.6×10⁵ | Optimum temp: 28°C\n" +
            "Enzyme M | Cofactor: Co²⁺ | Rate enhancement: 1.7×10⁸ | Optimum temp: 30°C",
        topicTag = "Enzymes & Experimental Analysis",
        explanation = "Enzyme M has an optimum temperature of 30°C, meaning it achieves its maximum catalytic efficiency there and cannot increase its rate enhancement further above 30°C (denaturation begins).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q40",
        prompt = "40. This item is based on the following diagram which depicts structural formula of a biological molecule. The molecule represented by the above structure is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("cellulose.", "amylopectin.", "fatty acid.", "glycerol."),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2015_bio_q40_cellulose",
        topicTag = "Biological Molecules",
        explanation = "Straight, unbranched parallel chains of β-1,4-linked glucose units stabilized by inter-chain hydrogen bonds represent cellulose microfibrils.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q41",
        prompt = "41. Which of the following is an Ethiopian endemic plant?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Noug seed", "Avocado", "Bahir zaf", "Bunna"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Biodiversity & Endemic Species",
        explanation = "Noug (Guizotia abyssinica) is a classic cultivated oilseed plant endemic/domesticated in the Ethiopian highlands (Avocado is Mesoamerican; Bahir zaf/Eucalyptus is Australian).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q42",
        prompt = "42. When a biologist shares her research findings with other fellow biologists, she is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "making her hypothesis.",
            "reporting her result.",
            "drawing her conclusion.",
            "analyzing her data.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Scientific Method",
        explanation = "Communicating/publishing experimental findings to peers in the scientific community is the final reporting stage of the scientific method.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q43",
        prompt = "43. Walia ibex is an endemic animal species in Ethiopia which is found in",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Nechisar National Park.",
            "Omo National Park.",
            "Bale Mountain National Park.",
            "Simien Mountain National Park.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Ethiopian Endemic Wildlife",
        explanation = "The endangered Walia ibex (Capra walie) inhabits the high cliffs and afro-alpine slopes of Simien Mountains National Park.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q44",
        prompt = "44. All of the following sentences are correct about pollution EXCEPT",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "deforestation increases the amount of CO₂ absorbed from the atmosphere.",
            "decomposition of dead bodies increases the amount of CO₂ in the atmosphere.",
            "burning fossil fuels increases pollution due to the release of hydrocarbons.",
            "burning of wood increases pollution by causing global dimming which blocks sunlight.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Pollution & Ecology",
        explanation = "Cutting down forests decreases photosynthetic CO₂ uptake, leaving more carbon dioxide in the atmosphere rather than increasing absorption.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q45",
        prompt = "45. This item is based on the table below which shows a list of molecules. In the table, which number holds only organic molecules?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2", "3", "4", "1"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = "Table of Molecules:\n" +
            "1: Calcium carbonate, glucose and methane\n" +
            "2: Carbon dioxide, linoleic acid and water\n" +
            "3: Linoleic acid, glucose and methane\n" +
            "4: Iron III oxide, glycine and glucose",
        topicTag = "Organic vs Inorganic Molecules",
        explanation = "Row 3 contains only carbon-hydrogen organic compounds (linoleic acid, glucose, methane); rows 1, 2, and 4 include inorganic CaCO₃, CO₂/H₂O, and Fe₂O₃.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q46",
        prompt = "46. Which of the following enzymes is correctly matched to the food stuffs it acts on?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Pepsin - protein",
            "Maltase - lipids",
            "Amylase - fats",
            "Trypsin - starch",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Digestive Enzymes",
        explanation = "Pepsin is a gastric protease that hydrolyzes proteins into polypeptides in acidic stomach juice (trypsin also digests proteins, amylase digests starch, and maltase digests maltose).",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q47",
        prompt = "47. Suppose your friend fails suddenly due to heart attack while he is playing football. The victim needs artificial breathing to keep him alive until medical support arrives. Which activity is strictly prohibited in this situation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Remove any obstacle from the mouth that might block the airway",
            "Open the airway by removing any obstacles from the mouth",
            "Make sure the airway is open and the head is tilted back",
            "Give mouth-to-mouth resuscitation if he is conscious",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "First Aid & Resuscitation",
        explanation = "Rescue breathing/mouth-to-mouth resuscitation is only administered to an unresponsive victim who has stopped breathing—never to a conscious person.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q48",
        prompt = "48. Consider the following figure which demonstrates air movements during breathing using the bell-jar model representing the lung. Which of the following breathing movements happens when air enters into and exits from the balloon lungs?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Air enters when the bell-jar thorax contracts.",
            "Air enters when the rubber sheet is pushed up.",
            "Air exits when Y-piece is rotated both clockwise and counter-clockwise.",
            "Air exits when the balloon lungs have higher pressure than the external environment.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_bio_q48_belljar",
        topicTag = "Respiratory Mechanics",
        explanation = "Pushing the rubber diaphragm upward reduces bell-jar volume and raises pressure inside the balloon lungs above atmospheric pressure, forcing air out.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q49",
        prompt = "49. Which one of the following structures of the heart is correctly matched with its function?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Right atrium - contracts and forces deoxygenated blood into the lungs",
            "Left ventricle - contracts and forces oxygenated blood around the body",
            "Right ventricle - contracts and forces blood into the left ventricles",
            "Left atrium - contracts and forces blood into the right ventricles",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Heart Anatomy & Function",
        explanation = "The thick muscular left ventricle pumps oxygenated blood through the aorta to the systemic circulation around the entire body.",
    ),
    ExamQuestion(
        id = "ee2015_nat_bio_q50",
        prompt = "50. In the aerobic cellular respiration",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Krebs cycle takes place in the cytoplasm.",
            "glycolysis takes place in the mitochondria.",
            "electron transport chain takes place in the cytoplasm.",
            "pyruvate enters into the mitochondria for further stages.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Cellular Respiration",
        explanation = "Glycolysis converts glucose to pyruvate in the cytoplasm; pyruvate then enters the mitochondrion for the link reaction, Krebs cycle, and electron transport chain.",
    ),
)
