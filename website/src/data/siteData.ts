export interface CourseInfo {
  id: string;
  subject: string;
  grades: string;
  streams: ('General' | 'Natural Science' | 'Social Science')[];
  banner: string;
  description: string;
  highlights: string[];
}

export interface FeatureInfo {
  id: string;
  icon: string;
  title: string;
  description: string;
  category: 'Study' | 'Exams' | 'Progress' | 'Access';
}

export interface ScreenshotInfo {
  src: string;
  title: string;
  caption: string;
}

export interface FaqInfo {
  question: string;
  answer: string;
}

/** Strictly reflects the real subjects found in the Smart Student Android source code. */
export const REAL_COURSES: CourseInfo[] = [
  {
    id: 'mathematics',
    subject: 'Mathematics',
    grades: 'Grades 9–12',
    streams: ['General', 'Natural Science', 'Social Science'],
    banner: '/images/img_course_math_banner.jpg',
    description: 'Unit-by-unit lessons, formulas, worked examples, flashcards, and exam practice across algebra, geometry, calculus, and statistics.',
    highlights: ['Worked examples', 'Formula summaries', 'Unit quizzes'],
  },
  {
    id: 'physics',
    subject: 'Physics',
    grades: 'Grades 9–12',
    streams: ['General', 'Natural Science'],
    banner: '/images/img_course_physics_banner.jpg',
    description: 'Structured coverage of mechanics, waves, electricity, magnetism, optics, and modern physics tailored for high school exams.',
    highlights: ['Chapter tests', 'Key equations', 'Model papers'],
  },
  {
    id: 'chemistry',
    subject: 'Chemistry',
    grades: 'Grades 9–12',
    streams: ['General', 'Natural Science'],
    banner: '/images/img_course_chemistry_banner.jpg',
    description: 'Core chemical principles, stoichiometry, bonding, equilibrium, electrochemistry, and organic chemistry with practice questions.',
    highlights: ['Unit notes', 'Flashcards', 'Entrance papers'],
  },
  {
    id: 'biology',
    subject: 'Biology',
    grades: 'Grades 9–12',
    streams: ['General', 'Natural Science'],
    banner: '/images/img_course_biology_banner.jpg',
    description: 'Comprehensive study materials spanning cell biology, genetics, human physiology, ecology, evolution, and biotechnology.',
    highlights: ['Textbook reader', 'Revision cards', 'Exam review'],
  },
  {
    id: 'english',
    subject: 'English',
    grades: 'Grades 9–12',
    streams: ['General', 'Natural Science', 'Social Science'],
    banner: '/images/img_course_english_banner.jpg',
    description: 'Grammar, reading comprehension, vocabulary, writing, and communication drills aligned with school and national exams.',
    highlights: ['Comprehension drills', 'Grammar notes', 'Past papers'],
  },
  {
    id: 'geography',
    subject: 'Geography',
    grades: 'Grades 9–12',
    streams: ['General', 'Social Science'],
    banner: '/images/img_course_geography_banner.jpg',
    description: 'Physical and human geography, map reading, climate systems, population dynamics, and Ethiopian geographic studies.',
    highlights: ['Map skills', 'Key terms', 'Unit summaries'],
  },
  {
    id: 'history',
    subject: 'History',
    grades: 'Grades 9–12',
    streams: ['General', 'Social Science'],
    banner: '/images/img_course_history_banner.jpg',
    description: 'Structured timelines and analytical notes covering Ethiopian, African, and world historical developments.',
    highlights: ['Timelines', 'Unit notes', 'Practice exams'],
  },
  {
    id: 'economics',
    subject: 'Economics',
    grades: 'Grades 9–12',
    streams: ['General', 'Social Science'],
    banner: '/images/img_course_economics_banner.jpg',
    description: 'Foundations of microeconomics, macroeconomics, demand and supply, production, market structures, and national income.',
    highlights: ['Concept guides', 'Formulas', 'Model questions'],
  },
  {
    id: 'it',
    subject: 'Information Technology',
    grades: 'Grades 9–12',
    streams: ['General', 'Natural Science', 'Social Science'],
    banner: '/images/img_course_it_banner.jpg',
    description: 'Practical computing concepts covering hardware, networking, databases, web technologies, cybersecurity, and digital literacy.',
    highlights: ['Core concepts', 'Quizzes', 'Flashcards'],
  },
  {
    id: 'agriculture',
    subject: 'Agriculture',
    grades: 'Grades 11–12',
    streams: ['Natural Science'],
    banner: '/images/img_course_agriculture_banner.jpg',
    description: 'Curriculum-aligned agricultural science topics covering crop production, soil management, livestock, and sustainable farming.',
    highlights: ['Unit lessons', 'Study notes', 'Key terms'],
  },
  {
    id: 'citizenship',
    subject: 'Citizenship Education',
    grades: 'Grades 9–10',
    streams: ['General'],
    banner: '/images/img_course_citizenship_banner.jpg',
    description: 'Civic principles, constitutional rights and duties, democratic governance, ethics, and active community participation.',
    highlights: ['Structured units', 'Summary notes', 'Self-check quizzes'],
  },
  {
    id: 'hpe',
    subject: 'Health and Physical Education',
    grades: 'Grades 9–10',
    streams: ['General'],
    banner: '/images/img_course_hpe_banner.jpg',
    description: 'Essential health education, fitness fundamentals, nutrition, safety, and personal well-being guidance for students.',
    highlights: ['Core topics', 'Concise notes', 'Unit review'],
  },
];

/** Strictly reflects real implemented features in Smart Student Android v3.4. */
export const REAL_FEATURES: FeatureInfo[] = [
  {
    id: 'accounts',
    icon: '👤',
    title: 'Student Accounts & Grade Profiles',
    description: 'Phone-and-password sign-in powered by Firebase Authentication with personalized Grade 9–12 and Natural/Social Science stream profiles.',
    category: 'Access',
  },
  {
    id: 'courses',
    icon: '📚',
    title: 'Structured Grade 9–12 Courses',
    description: 'Organized units and sub-lessons across 12 real curriculum subjects featuring key points, formulas, and worked examples.',
    category: 'Study',
  },
  {
    id: 'notes',
    icon: '📝',
    title: 'Concise Notes & Bookmarks',
    description: 'Unit-level short notes with read-status tracking and bookmarking so students can review key concepts right before exams.',
    category: 'Study',
  },
  {
    id: 'textbooks',
    icon: '📖',
    title: 'Offline-Ready Textbook Reader',
    description: 'Built-in unit textbook reader allowing students to read Grade 9–12 study texts directly inside the app with fast local caching.',
    category: 'Study',
  },
  {
    id: 'flashcards',
    icon: '🗂️',
    title: 'Interactive Flashcards',
    description: 'Active-recall flip cards with Known and Needs Revision tracking to strengthen memorization of definitions and formulas.',
    category: 'Study',
  },
  {
    id: 'videos',
    icon: '🎬',
    title: 'Subject Video Lessons',
    description: 'Curated educational video lessons integrated by subject and unit with watch-progress tracking.',
    category: 'Study',
  },
  {
    id: 'exams',
    icon: '⏱️',
    title: 'Quizzes, Model & Entrance Exams',
    description: 'Topic-by-topic chapter quizzes, mid/final exams, Grade 12 model exams, and national entrance exam papers with Timer and Practice modes.',
    category: 'Exams',
  },
  {
    id: 'explanations',
    icon: '💡',
    title: 'Answer Reviews & Explanations',
    description: 'Instant grading with step-by-step explanations after practice and completed exam attempts (including bilingual support where provided).',
    category: 'Exams',
  },
  {
    id: 'results',
    icon: '📊',
    title: 'Exam Results & Analytics',
    description: 'Detailed scorecards showing total marks, percentage, correct/incorrect/unanswered counts, pass/fail status, and subject history.',
    category: 'Progress',
  },
  {
    id: 'planner',
    icon: '📅',
    title: 'Study Planner & Daily Streaks',
    description: 'Create and track study tasks by subject, duration, priority, and due bucket alongside daily learning streaks and achievements.',
    category: 'Progress',
  },
  {
    id: 'languages',
    icon: '🌍',
    title: 'Multi-Language & Theme Modes',
    description: 'Switch between English, Afaan Oromoo, and Amharic, and personalize the interface with Light, Dark, Green, and Red themes.',
    category: 'Access',
  },
  {
    id: 'offline',
    icon: '⚡',
    title: 'Fast Local Storage & Privacy Controls',
    description: 'Private on-device caching for quick offline reading, zero ad/analytics SDKs, an in-app Privacy Policy, and self-service Account Deletion.',
    category: 'Access',
  },
];

export const APP_SCREENSHOTS: ScreenshotInfo[] = [
  {
    src: '/images/screenshots/screen-exams.png',
    title: 'Entrance & Model Exams',
    caption: 'Browse official past entrance papers and model exams organized clearly by year and subject.',
  },
  {
    src: '/images/screenshots/screen-pilot.png',
    title: 'Pilot Exam Simulation',
    caption: 'Track your combined score across all subjects in a realistic multi-subject simulation.',
  },
  {
    src: '/images/screenshots/screen-quizzes.png',
    title: 'Topic-by-Topic Quizzes',
    caption: 'Practice chapter quizzes grade by grade and unit by unit before sitting major exams.',
  },
  {
    src: '/images/screenshots/screen-notes.png',
    title: 'Unit Short Notes',
    caption: 'Concise, easy-to-scan notes organized for every grade and chapter.',
  },
  {
    src: '/images/screenshots/screen-textbook.png',
    title: 'Built-in Textbook Reader',
    caption: 'Read structured textbook content directly inside Smart Student, ready for fast offline study.',
  },
];

export const HOME_FAQS: FaqInfo[] = [
  {
    question: 'Which students is Smart Student built for?',
    answer: 'Smart Student is designed for Grade 9, Grade 10, Grade 11, and Grade 12 high school students across General, Natural Science, and Social Science streams.',
  },
  {
    question: 'Does Smart Student show ads or use tracking SDKs?',
    answer: 'No. The current Android release (v3.4) does not display advertisements and does not include third-party advertising, Firebase Analytics, or Crashlytics SDKs.',
  },
  {
    question: 'Can I use Smart Student offline?',
    answer: 'Yes. Course content, notes, flashcards, and textbook units are cached locally on your device using Android private app storage so you can keep studying without constant internet access.',
  },
  {
    question: 'Which languages are supported?',
    answer: 'The app supports English, Afaan Oromoo, and Amharic interface languages.',
  },
  {
    question: 'Do I need an account to use the app?',
    answer: 'Some learning content can be browsed without signing in, while quizzes, exams, synced progress, study planner backups, and subscription verification require a student account.',
  },
  {
    question: 'How do I delete my account and personal data?',
    answer: 'Open the app and go to Profile → Privacy & Security → Delete Account, or visit our public Account Deletion page (/delete-account) to request deletion by email.',
  },
];
