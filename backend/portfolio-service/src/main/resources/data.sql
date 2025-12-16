-- Insert categories from frontend portfolio.js
-- Projects categories (no color field - categories use single color in frontend)
INSERT INTO categories (name, slug, description) VALUES
('Official Website', 'official-website', 'Official corporate and brand websites')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('E-commerce Store', 'e-commerce-store', 'E-commerce stores and online shops')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('E-commerce Platform', 'e-commerce-platform', 'Full-featured e-commerce platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('E-commerce', 'e-commerce', 'E-commerce solutions')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('E-commerce & CMS', 'e-commerce-cms', 'E-commerce with content management')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('SaaS Platform', 'saas-platform', 'Software as a Service platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Agency Platform', 'agency-platform', 'Marketing and communication agency platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Tourism Platform', 'tourism-platform', 'Tourism and travel booking platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Travel Platform', 'travel-platform', 'Travel and MICE platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Automotive Platform', 'automotive-platform', 'Automotive industry platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Financial Services', 'financial-services', 'Financial services platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Financial Platform', 'financial-platform', 'Financial technology platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Education Platform', 'education-platform', 'Educational and learning platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Big Data Solutions', 'big-data-solutions', 'Big Data analytics and solutions')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Healthcare Platform', 'healthcare-platform', 'Healthcare and medical platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('PLV Solutions', 'plv-solutions', 'Point of sale display solutions')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Office Furniture', 'office-furniture', 'Office furniture and workspace design')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Interactive Games', 'interactive-games', 'Interactive gaming platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Digital Chronicle', 'digital-chronicle', 'Digital journal and chronicle platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Heritage Platform', 'heritage-platform', 'Cultural heritage and preservation platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Marketplace Platform', 'marketplace-platform', 'Multi-vendor marketplace platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Event Platform', 'event-platform', 'Event management and booking platforms')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('AI/ML Project', 'ai-ml-project', 'Artificial Intelligence and Machine Learning projects')
ON CONFLICT (slug) DO NOTHING;

-- Technical categories (for certificates and technical projects)
INSERT INTO categories (name, slug, description) VALUES
('Frontend', 'frontend', 'Frontend development projects')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Backend', 'backend', 'Backend development projects')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('DevOps', 'devops', 'DevOps and infrastructure projects')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Cloud', 'cloud', 'Cloud computing projects')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Programming', 'programming', 'Programming and software development')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO categories (name, slug, description) VALUES
('Marketing', 'marketing', 'Digital marketing and e-commerce marketing')
ON CONFLICT (slug) DO NOTHING;


-- Insert all projects from frontend portfolio.js
-- Project 1: KGM Maroc
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'KGM Maroc', (SELECT id FROM categories WHERE slug = 'official-website' LIMIT 1), '2025',
       'Moroccan website for KG Mobility (formerly SsangYong), a South Korean automotive manufacturer established in 1954. Launched in late 2025, marking their remarkable and aspirational entry into the Moroccan market with full SEO optimization.',
       'orange', 'https://kg-mobility.ma/', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'KGM Maroc');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Official Website' FROM projects p WHERE p.title = 'KGM Maroc'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Official Website');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'SEO Optimized' FROM projects p WHERE p.title = 'KGM Maroc'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'SEO Optimized');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Market Entry' FROM projects p WHERE p.title = 'KGM Maroc'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Market Entry');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multilingual' FROM projects p WHERE p.title = 'KGM Maroc'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multilingual');

-- Project 2: Biomedica
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Biomedica', (SELECT id FROM categories WHERE slug = 'e-commerce-store' LIMIT 1), '2025',
       'Medical supplies e-commerce experience with 200+ regulated products, live currency conversion, multilanguage UX, and SEO tuned to rank among the top healthcare stores in Morocco.',
       'pink', 'https://biomedica.ma', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Biomedica');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, '200+ Products' FROM projects p WHERE p.title = 'Biomedica'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = '200+ Products');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Currency Exchange' FROM projects p WHERE p.title = 'Biomedica'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Currency Exchange');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multilanguage' FROM projects p WHERE p.title = 'Biomedica'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multilanguage');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Top-tier SEO' FROM projects p WHERE p.title = 'Biomedica'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Top-tier SEO');

-- Project 3: Chainest
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Chainest', (SELECT id FROM categories WHERE slug = 'e-commerce-platform' LIMIT 1), '2025',
       'Premium women''s activewear e-commerce platform featuring workout sets, leggings, and tracksuits with seamless shopping experience, wishlist functionality, and Instagram integration.',
       'pink', 'https://www.chainestore.com/', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Chainest');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'E-commerce' FROM projects p WHERE p.title = 'Chainest'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'E-commerce');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Product Catalog' FROM projects p WHERE p.title = 'Chainest'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Product Catalog');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Shopping Cart' FROM projects p WHERE p.title = 'Chainest'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Shopping Cart');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Wishlist System' FROM projects p WHERE p.title = 'Chainest'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Wishlist System');

-- Project 4: ChattiAI
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'ChattiAI', (SELECT id FROM categories WHERE slug = 'saas-platform' LIMIT 1), '2025',
       'Multi-tenant AI conversational agent platform with real-time tracking, secure storage, and credit-based system architecture.',
       'purple', 'https://chattiai.com', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'ChattiAI');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multi-tenant Architecture' FROM projects p WHERE p.title = 'ChattiAI'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multi-tenant Architecture');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Real-time Analytics' FROM projects p WHERE p.title = 'ChattiAI'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Real-time Analytics');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Credit System' FROM projects p WHERE p.title = 'ChattiAI'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Credit System');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Secure Storage' FROM projects p WHERE p.title = 'ChattiAI'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Secure Storage');

-- Project 5: Marcomedge
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Marcomedge', (SELECT id FROM categories WHERE slug = 'agency-platform' LIMIT 1), '2025',
       'Award-winning communication agency platform (Agency of the Year 2024) showcasing integrated campaigns for Coca-Cola, P&G, Nestlé, Nike, Microsoft.',
       'blue', 'https://marcomedge.ma', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Marcomedge');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, '360° Communication' FROM projects p WHERE p.title = 'Marcomedge'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = '360° Communication');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Digital Marketing' FROM projects p WHERE p.title = 'Marcomedge'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Digital Marketing');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Event Management' FROM projects p WHERE p.title = 'Marcomedge'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Event Management');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Award-Winning' FROM projects p WHERE p.title = 'Marcomedge'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Award-Winning');

-- Project 6: Marrakech Sweet Travel
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Marrakech Sweet Travel', (SELECT id FROM categories WHERE slug = 'tourism-platform' LIMIT 1), '2025',
       'Dynamic tour booking platform for activities and excursions from Marrakech with integrated reservation system and partner integrations.',
       'blue', 'https://www.marrakechsweettravel.com', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Marrakech Sweet Travel');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Tour Booking' FROM projects p WHERE p.title = 'Marrakech Sweet Travel'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Tour Booking');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Activity Management' FROM projects p WHERE p.title = 'Marrakech Sweet Travel'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Activity Management');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Partner Integration' FROM projects p WHERE p.title = 'Marrakech Sweet Travel'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Partner Integration');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'SEO Optimized' FROM projects p WHERE p.title = 'Marrakech Sweet Travel'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'SEO Optimized');

-- Project 7: Soueast
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Soueast', (SELECT id FROM categories WHERE slug = 'automotive-platform' LIMIT 1), '2025',
       'Premium multilingual (FR/EN) automotive website with CRM integration for lead management, test drive requests, and client tracking.',
       'orange', 'https://soueast.ma', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Soueast');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multilingual' FROM projects p WHERE p.title = 'Soueast'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multilingual');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'CRM Integration' FROM projects p WHERE p.title = 'Soueast'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'CRM Integration');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Lead Management' FROM projects p WHERE p.title = 'Soueast'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Lead Management');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Premium Design' FROM projects p WHERE p.title = 'Soueast'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Premium Design');

-- Project 8: Barid Cash
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Barid Cash', (SELECT id FROM categories WHERE slug = 'financial-services' LIMIT 1), '2025',
       'Digital financial services platform for money transfers with interactive agency locator, fee calculator, and Western Union partnership integration.',
       'pink', 'https://baridcash.ma', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Barid Cash');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Money Transfers' FROM projects p WHERE p.title = 'Barid Cash'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Money Transfers');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Agency Locator' FROM projects p WHERE p.title = 'Barid Cash'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Agency Locator');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Fee Calculator' FROM projects p WHERE p.title = 'Barid Cash'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Fee Calculator');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Partner Integration' FROM projects p WHERE p.title = 'Barid Cash'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Partner Integration');

-- Project 9: Una
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Una', (SELECT id FROM categories WHERE slug = 'education-platform' LIMIT 1), '2024',
       'Modern educational platform promoting university enrollments for Atlantic Business School, Engineering School, and Executive Center.',
       'blue', 'https://una.ma', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Una');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multi-School Platform' FROM projects p WHERE p.title = 'Una'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multi-School Platform');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Student Enrollment' FROM projects p WHERE p.title = 'Una'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Student Enrollment');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Responsive Design' FROM projects p WHERE p.title = 'Una'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Responsive Design');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Video Integration' FROM projects p WHERE p.title = 'Una'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Video Integration');

-- Project 10: Systemiks
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Systemiks', (SELECT id FROM categories WHERE slug = 'big-data-solutions' LIMIT 1), '2024',
       'Big Data analytics platform helping businesses transform data into competitive advantages through advanced collection, analysis, and visualization.',
       'green', 'https://systemiks.ca/en/', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Systemiks');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Big Data Analytics' FROM projects p WHERE p.title = 'Systemiks'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Big Data Analytics');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Data Visualization' FROM projects p WHERE p.title = 'Systemiks'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Data Visualization');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Business Intelligence' FROM projects p WHERE p.title = 'Systemiks'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Business Intelligence');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Custom Solutions' FROM projects p WHERE p.title = 'Systemiks'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Custom Solutions');

-- Project 11: Sterifil
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Sterifil', (SELECT id FROM categories WHERE slug = 'healthcare-platform' LIMIT 1), '2024',
       'Medical sterilization and device manufacturing platform with 37+ years of experience, GMP & ISO certified, serving international markets.',
       'orange', 'https://sterifil.com/', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Sterifil');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Medical Devices' FROM projects p WHERE p.title = 'Sterifil'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Medical Devices');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'ISO Certified' FROM projects p WHERE p.title = 'Sterifil'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'ISO Certified');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'International' FROM projects p WHERE p.title = 'Sterifil'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'International');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, '220+ Products' FROM projects p WHERE p.title = 'Sterifil'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = '220+ Products');

-- Project 12: PLV Performance
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'PLV Performance', (SELECT id FROM categories WHERE slug = 'plv-solutions' LIMIT 1), '2024',
       'Custom point-of-sale display solutions for major brands including Coca-Cola, Crédit Agricole, and Carrefour.',
       'pink', 'https://performanceplv.ma/', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'PLV Performance');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Custom PLV' FROM projects p WHERE p.title = 'PLV Performance'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Custom PLV');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multi-Material' FROM projects p WHERE p.title = 'PLV Performance'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multi-Material');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Brand Solutions' FROM projects p WHERE p.title = 'PLV Performance'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Brand Solutions');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'End-to-End' FROM projects p WHERE p.title = 'PLV Performance'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'End-to-End');

-- Project 13: Trarem
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Trarem', (SELECT id FROM categories WHERE slug = 'office-furniture' LIMIT 1), '2024',
       'Professional office furniture and workspace design platform featuring partnerships with Herman Miller, Interstuhl, and Bene.',
       'purple', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Trarem');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Office Design' FROM projects p WHERE p.title = 'Trarem'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Office Design');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Premium Brands' FROM projects p WHERE p.title = 'Trarem'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Premium Brands');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Showrooms' FROM projects p WHERE p.title = 'Trarem'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Showrooms');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Space Planning' FROM projects p WHERE p.title = 'Trarem'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Space Planning');

-- Project 14: Mecomar Games
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Mecomar Games', (SELECT id FROM categories WHERE slug = 'interactive-games' LIMIT 1), '2024',
       'Three engaging environmental games: Quiz, Memory Matching, and Wheel of Fortune with success/failure tracking and user management.',
       'green', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Mecomar Games');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Quiz System' FROM projects p WHERE p.title = 'Mecomar Games'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Quiz System');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Memory Game' FROM projects p WHERE p.title = 'Mecomar Games'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Memory Game');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Wheel of Fortune' FROM projects p WHERE p.title = 'Mecomar Games'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Wheel of Fortune');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'User Tracking' FROM projects p WHERE p.title = 'Mecomar Games'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'User Tracking');

-- Project 15: Pesme de Marrakech
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Pesme de Marrakech', (SELECT id FROM categories WHERE slug = 'digital-chronicle' LIMIT 1), '2024',
       'Personal digital journal platform showcasing Moroccan culture through photobooks, videobooks, and personal reflections.',
       'orange', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Pesme de Marrakech');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Content Management' FROM projects p WHERE p.title = 'Pesme de Marrakech'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Content Management');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Media Gallery' FROM projects p WHERE p.title = 'Pesme de Marrakech'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Media Gallery');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Personal Branding' FROM projects p WHERE p.title = 'Pesme de Marrakech'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Personal Branding');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Cultural Focus' FROM projects p WHERE p.title = 'Pesme de Marrakech'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Cultural Focus');

-- Project 16: Nooco
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Nooco', (SELECT id FROM categories WHERE slug = 'e-commerce' LIMIT 1), '2024',
       'Vibrant chocolate brand e-commerce platform celebrating Moroccan chocolate with engaging visuals and immersive user experience.',
       'pink', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Nooco');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'E-commerce' FROM projects p WHERE p.title = 'Nooco'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'E-commerce');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Brand Identity' FROM projects p WHERE p.title = 'Nooco'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Brand Identity');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Interactive Design' FROM projects p WHERE p.title = 'Nooco'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Interactive Design');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Product Showcase' FROM projects p WHERE p.title = 'Nooco'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Product Showcase');

-- Project 17: SOREC
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'SOREC', (SELECT id FROM categories WHERE slug = 'heritage-platform' LIMIT 1), '2024',
       'Immersive platform promoting Moroccan equestrian heritage with detailed infrastructure mapping, multilingual support (FR/EN/AR), and event management.',
       'purple', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'SOREC');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multilingual' FROM projects p WHERE p.title = 'SOREC'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multilingual');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Heritage Mapping' FROM projects p WHERE p.title = 'SOREC'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Heritage Mapping');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Event Platform' FROM projects p WHERE p.title = 'SOREC'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Event Platform');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Cultural Preservation' FROM projects p WHERE p.title = 'SOREC'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Cultural Preservation');

-- Project 18: M Travel & Mice
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'M Travel & Mice', (SELECT id FROM categories WHERE slug = 'travel-platform' LIMIT 1), '2024',
       'Professional business travel and MICE platform specializing in conferences, seminars, team building, and luxury travel experiences.',
       'green', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'M Travel & Mice');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'MICE Solutions' FROM projects p WHERE p.title = 'M Travel & Mice'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'MICE Solutions');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Business Travel' FROM projects p WHERE p.title = 'M Travel & Mice'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Business Travel');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Event Planning' FROM projects p WHERE p.title = 'M Travel & Mice'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Event Planning');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Luxury Experiences' FROM projects p WHERE p.title = 'M Travel & Mice'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Luxury Experiences');

-- Project 19: OCP Visual Creation
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'OCP Visual Creation', (SELECT id FROM categories WHERE slug = 'ai-ml-project' LIMIT 1), '2024',
       'Innovative AI-powered solution transforming facial images into unique anime-style artwork with precise face detection and background removal.',
       'orange', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'OCP Visual Creation');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'AI/ML' FROM projects p WHERE p.title = 'OCP Visual Creation'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'AI/ML');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Face Detection' FROM projects p WHERE p.title = 'OCP Visual Creation'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Face Detection');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Style Transfer' FROM projects p WHERE p.title = 'OCP Visual Creation'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Style Transfer');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Image Processing' FROM projects p WHERE p.title = 'OCP Visual Creation'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Image Processing');

-- Project 20: Hygimar
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Hygimar', (SELECT id FROM categories WHERE slug = 'e-commerce-cms' LIMIT 1), '2024',
       'Complete digital platform for cleaning solutions leader with modern public website and powerful backoffice for product, order, and user management.',
       'pink', 'https://hygimar.ma', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Hygimar');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'E-commerce' FROM projects p WHERE p.title = 'Hygimar'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'E-commerce');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Backoffice' FROM projects p WHERE p.title = 'Hygimar'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Backoffice');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Product Management' FROM projects p WHERE p.title = 'Hygimar'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Product Management');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Order Tracking' FROM projects p WHERE p.title = 'Hygimar'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Order Tracking');

-- Project 21: Creditexpert
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Creditexpert', (SELECT id FROM categories WHERE slug = 'financial-platform' LIMIT 1), '2024',
       'Personalized financial consulting platform simplifying credit research for individuals and businesses with free consultation tools.',
       'purple', 'https://creditexpert.ma', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Creditexpert');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Financial Services' FROM projects p WHERE p.title = 'Creditexpert'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Financial Services');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Credit Solutions' FROM projects p WHERE p.title = 'Creditexpert'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Credit Solutions');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Client Portal' FROM projects p WHERE p.title = 'Creditexpert'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Client Portal');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Consultation Tools' FROM projects p WHERE p.title = 'Creditexpert'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Consultation Tools');

-- Project 22: Marché Dar Essalam
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'Marché Dar Essalam', (SELECT id FROM categories WHERE slug = 'marketplace-platform' LIMIT 1), '2024',
       'Immersive digital experience for premium market showcasing shopping, gastronomy, culture, events, and RSE initiatives with interactive floor plan.',
       'green', 'https://www.lemarchedaressalam.ma/', NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'Marché Dar Essalam');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Interactive Map' FROM projects p WHERE p.title = 'Marché Dar Essalam'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Interactive Map');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Multi-Section' FROM projects p WHERE p.title = 'Marché Dar Essalam'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Multi-Section');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'RSE Showcase' FROM projects p WHERE p.title = 'Marché Dar Essalam'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'RSE Showcase');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Event Calendar' FROM projects p WHERE p.title = 'Marché Dar Essalam'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Event Calendar');

-- Project 23: HBS Morocco 2023
INSERT INTO projects (title, category_id, year, description, color, url, image_url, featured, created_at, updated_at)
SELECT 'HBS Morocco 2023', (SELECT id FROM categories WHERE slug = 'event-platform' LIMIT 1), '2023',
       'Elegant event management platform for HBS OPM30 class reunion in Marrakech with secure online payment integration via CMI.',
       'blue', NULL, NULL, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM projects WHERE title = 'HBS Morocco 2023');

INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Event Management' FROM projects p WHERE p.title = 'HBS Morocco 2023'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Event Management');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Online Payment' FROM projects p WHERE p.title = 'HBS Morocco 2023'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Online Payment');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Room Booking' FROM projects p WHERE p.title = 'HBS Morocco 2023'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Room Booking');
INSERT INTO project_highlights (project_id, highlights)
SELECT p.id, 'Secure Transactions' FROM projects p WHERE p.title = 'HBS Morocco 2023'
AND NOT EXISTS (SELECT 1 FROM project_highlights ph WHERE ph.project_id = p.id AND ph.highlights = 'Secure Transactions');

-- Insert all certificates from frontend portfolio.js
INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('IBM Java Developer', 'IBM', '2025', 'IBM', 'Programming', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Foundations of Digital Marketing and E-commerce', 'Google', '2025', 'Google', 'Marketing', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Make the Sale: Build, Launch, and Manage E-commerce Stores', 'Google', '2025', 'Google', 'E-commerce', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Introduction to Cloud Computing', 'IBM', '2025', 'IBM', 'Cloud', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Virtual Networks in Azure', 'Whizlabs', '2025', 'Azure', 'Cloud', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Introduction to Containers w/ Docker, Kubernetes & OpenShift', 'IBM', '2025', 'IBM', 'DevOps', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('React Basics', 'Meta', '2025', 'Meta', 'Frontend', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Introduction to Java and Object-Oriented Programming', 'University of Pennsylvania', '2025', 'UPenn', 'Programming', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Building Scalable Java Microservices with Spring Boot and Spring Cloud', 'Coursera', '2025', 'Java', 'Backend', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Advanced Spring Cloud Microservices & Deployment with Docker', 'Coursera', '2025', 'Java', 'DevOps', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;

INSERT INTO certificates (name, issuer, date, badge, category, credential_url, created_at, updated_at)
VALUES ('Spring, JPA, Testing, and Legacy Microservices', 'Coursera', '2025', 'Java', 'Backend', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;
