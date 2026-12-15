
# ============================================================
# PROCTOR - Génération du dossier PDF
# Markdown -> HTML (Pandoc) -> PDF (WeasyPrint)
# ============================================================

PANDOC_OPTS = --standalone --css=style.css --pdf-engine=weasyprint -V document-css=false -M lang=fr

# Images utilisées dans dossier.md
IMAGES = \
	part-ia/f1-affaire-sous-contrainte.svg \
	part-ia/f2-moteur-deduction.svg \
	part-ia/f3-graphe-campus.svg \
	part-ia/f4-filtrage-hypotheses.svg \
	part-ia/dossier-lancement.png \
	part-ia/f1-enquete-du-jour.svg \
	part-ia/f2-evaluation-difficulte.svg \
	part-ia/f3-campus-du-jour.svg \
	part-ia/f4-score-optimal.svg \
	part-ia/equipe-v0.2.0.svg \
	part-ia.svg \
	outils/f1-diagramme-classe.jpeg \
	outils/f2-diagramme-classe.png \
	outils/f3-diagramme-classe.svg \
	outils/f4-diagramme-classe.svg

# ============================================================
# PDF principal
# ============================================================

dossier.pdf: dossier.md style.css $(IMAGES)
	pandoc dossier.md -o $@ $(PANDOC_OPTS)

# ============================================================
# Graphique global IA / humain
# ============================================================

part-ia.svg: part-ia.json outils/araignee.py
	python3 outils/araignee.py $< $@

# ============================================================
# Graphiques individuels F1, F2, F3 et F4
# ============================================================

part-ia/%.svg: part-ia/%.json outils/araignee.py
	python3 outils/araignee.py $< $@

# ============================================================
# Documentation du dépôt modèle
# ============================================================

documentation: ../documentation.pdf

../documentation.pdf: ../documentation.md style.css documentation.css exemples/part-ia-template.svg
	cd .. && pandoc documentation.md -o documentation.pdf \
		--standalone \
		--css=doc/style.css \
		--css=doc/documentation.css \
		--pdf-engine=weasyprint \
		-V document-css=false \
		-M lang=fr

exemples/part-ia-template.svg: exemples/part-ia-template.json outils/araignee.py
	python3 outils/araignee.py $< $@

# ============================================================
# GitHub Pages
# ============================================================

site: dossier.pdf
	rm -rf ../build/site
	mkdir -p ../build/site
	cp -R ../site/. ../build/site/
	cp dossier.pdf $(IMAGES) ../build/site/

# ============================================================
# Nettoyage
# ============================================================

.PHONY: clean documentation site

clean:
	rm -f dossier.pdf part-ia.svg
	rm -f part-ia/f1-affaire-sous-contrainte.svg
	rm -f part-ia/f2-moteur-deduction.svg
	rm -f part-ia/f3-graphe-campus.svg
	rm -f part-ia/f4-filtrage-hypotheses.svg
