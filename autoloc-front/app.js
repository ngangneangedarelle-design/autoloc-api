const API = "http://localhost:8080";

// ===== AU CHARGEMENT =====
window.onload = function() {
    const client = JSON.parse(localStorage.getItem("clientConnecte"));
    if (client) {
        afficherAccueilConnecte(client);
    } else {
        afficherEcranAccueil();
    }
};

function afficherMenuConnecte(oui) {
    const menu = document.getElementById("menu-principal");
    if (menu) menu.style.display = oui ? "block" : "none";
}

// ===== ECRAN D'ARRIVÉE - PAS CONNECTÉ =====
function afficherEcranAccueil() {
    afficherMenuConnecte(false);
    document.getElementById("message-bienvenue").innerText = "";
    document.getElementById("auth-zone").innerHTML = "";
    document.getElementById("titre").innerText = "Bienvenue sur AutoLoc 🚗";
    document.getElementById("contenu").innerHTML = `
        <div style="text-align:center; padding:20px;">
            <p style="font-size:18px;">Déjà client chez nous ?</p>
            <button onclick="afficherFormConnexion()" style="background:#1a73e8; color:white; padding:15px 30px; border:none; border-radius:25px; cursor:pointer; font-size:16px; margin:10px; width:80%;">Se connecter</button>
            <p style="margin:20px;">— OU —</p>
            <p style="font-size:18px;">Pas encore de compte ?</p>
            <button onclick="afficherFormInscription()" style="background:#ff9800; color:white; padding:15px 30px; border:none; border-radius:25px; cursor:pointer; font-size:16px; margin:10px; width:80%;">Créer mon compte</button>
        </div>
    `;
}

// ===== ECRAN CONNECTÉ -> DIRECT RÉSERVATIONS =====
function afficherAccueilConnecte(client) {
    afficherMenuConnecte(true);
    document.getElementById("message-bienvenue").innerText = "Bonjour " + client.prenom + " " + client.nom + " ! ✅";
    document.getElementById("auth-zone").innerHTML = `<button onclick="deconnecter()" style="background:white; color:#1a73e8; border:none; padding:8px 15px; border-radius:20px; cursor:pointer; font-weight:bold;">Se déconnecter</button>`;
    // On envoie direct sur les réservations
    afficherMesReservations();
}

// ===== AUTH =====
function afficherFormInscription() {
    afficherMenuConnecte(false);
    document.getElementById("titre").innerText = "Inscription";
    document.getElementById("contenu").innerHTML = `
        <div>
            <p><input id="ins-nom" placeholder="Nom" style="padding:10px; width:90%; margin:5px;"></p>
            <p><input id="ins-prenom" placeholder="Prénom" style="padding:10px; width:90%; margin:5px;"></p>
            <p><input id="ins-email" type="email" placeholder="Email" style="padding:10px; width:90%; margin:5px;"></p>
            <p><input id="ins-tel" placeholder="Téléphone" style="padding:10px; width:90%; margin:5px;"></p>
            <p><input id="ins-permis" placeholder="N° Permis" style="padding:10px; width:90%; margin:5px;"></p>
            <button onclick="inscrire()" style="background:#ff9800; color:white; padding:10px 20px; border:none; border-radius:20px; cursor:pointer;">Créer mon compte</button>
        </div>
        <p>Déjà un compte ? <a href="#" onclick="afficherFormConnexion()">Se connecter</a></p>
        <p><a href="#" onclick="afficherEcranAccueil()">← Retour</a></p>
    `;
}

async function inscrire() {
    const nouveauClient = {
        nom: document.getElementById("ins-nom").value.trim(),
        prenom: document.getElementById("ins-prenom").value.trim(),
        email: document.getElementById("ins-email").value.trim(),
        telephone: document.getElementById("ins-tel").value.trim(),
        numPermis: document.getElementById("ins-permis").value.trim(),
        dateInscription: new Date().toISOString().split("T")[0]
    };
    if (!nouveauClient.nom || !nouveauClient.prenom || !nouveauClient.email || !nouveauClient.numPermis) {
        alert("Remplis Nom, Prénom, Email et N° Permis !");
        return;
    }
    try {
        const res = await fetch(API + "/clients", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(nouveauClient)
        });
        if (res.ok) {
            alert("Compte créé ! Connecte-toi maintenant !");
            afficherFormConnexion();
        } else {
            alert("Erreur : " + res.status + " - " + await res.text());
        }
    } catch (e) {
        alert("Back non lancé ! Vérifie IntelliJ sur 8080");
    }
}

function afficherFormConnexion() {
    afficherMenuConnecte(false);
    document.getElementById("titre").innerText = "Connexion";
    document.getElementById("contenu").innerHTML = `
        <div>
            <p><input id="log-email" type="email" placeholder="Email" style="padding:10px; width:90%; margin:5px;"></p>
            <p><input id="log-permis" placeholder="N° Permis" style="padding:10px; width:90%; margin:5px;"></p>
            <button onclick="connecter()" style="background:#1a73e8; color:white; padding:10px 20px; border:none; border-radius:20px; cursor:pointer;">Se connecter</button>
        </div>
        <p>Pas encore de compte ? <a href="#" onclick="afficherFormInscription()">S'inscrire</a></p>
        <p><a href="#" onclick="afficherEcranAccueil()">← Retour</a></p>
    `;
}

async function connecter() {
    const email = document.getElementById("log-email").value.trim();
    const permis = document.getElementById("log-permis").value.trim();
    try {
        const res = await fetch(API + "/clients");
        const clients = await res.json();
        const trouve = clients.find(c => c.email === email && String(c.numPermis) === String(permis));
        if (trouve) {
            localStorage.setItem("clientConnecte", JSON.stringify(trouve));
            afficherAccueilConnecte(trouve);
        } else {
            alert("Email ou n° permis incorrect !");
        }
    } catch (e) {
        alert("Back non lancé ! Vérifie IntelliJ sur 8080");
    }
}

function deconnecter() {
    localStorage.removeItem("clientConnecte");
    location.reload();
}

// ===== PAGES RÉSERVÉES - CONNECTÉ UNIQUEMENT =====
async function afficherClients() {
    const client = JSON.parse(localStorage.getItem("clientConnecte"));
    if (!client) { afficherEcranAccueil(); return; }
    afficherMenuConnecte(true);
    document.getElementById("titre").innerText = "Clients";
    try {
        const res = await fetch(API + "/clients");
        const clients = await res.json();
        let html = "";
        clients.forEach(c => {
            html += `<div style="border:1px solid #ddd; padding:10px; margin:10px; border-radius:10px;">
                <b>${c.prenom} ${c.nom}</b> - ${c.email}<br>
                Tél: ${c.telephone || ""} - Permis: ${c.numPermis || ""}
            </div>`;
        });
        document.getElementById("contenu").innerHTML = html || "Aucun client";
    } catch (e) {
        document.getElementById("contenu").innerHTML = "Impossible de joindre le Back !";
    }
}

// ===== CORRIGÉ : tarifJournalier + statut DISPONIBLE =====
async function afficherVehicules() {
    const client = JSON.parse(localStorage.getItem("clientConnecte"));
    if (!client) { afficherEcranAccueil(); return; }
    afficherMenuConnecte(true);
    document.getElementById("titre").innerText = "Nos Véhicules";
    try {
        const res = await fetch(API + "/vehicules");
        const vehicules = await res.json();
        let html = "";
        vehicules.forEach(v => {
            const prix = v.tarifJournalier || v.tarifsJournalier || "?";
            const id = v.idVehicule || v.id;
            // CORRIGÉ ICI : ton Back envoie statut="DISPONIBLE", pas disponible=true
            const estDispo = v.disponible === true || v.statut === "DISPONIBLE" || v.statut === "Disponible";
            html += `<div style="border:1px solid #ddd; padding:10px; margin:10px; border-radius:10px;">
                <b>${v.marque} ${v.modele}</b> - ${prix}€/jour<br>
                <span>${estDispo ? "✅ Disponible" : "❌ Indisponible"}</span><br>
                <button onclick="reserverVehicule(${id})" style="background:#ff9800; color:white; border:none; padding:8px 15px; border-radius:20px; cursor:pointer; margin-top:5px;">Réserver</button>
            </div>`;
        });
        document.getElementById("contenu").innerHTML = html || "Aucun véhicule";
    } catch (e) {
        document.getElementById("contenu").innerHTML = "Impossible de joindre le Back !";
    }
}

// ===== MODIFIÉ : bouton Confirmer pour les EN_ATTENTE =====
async function afficherMesReservations() {
    const client = JSON.parse(localStorage.getItem("clientConnecte"));
    if (!client) { afficherEcranAccueil(); return; }
    afficherMenuConnecte(true);
    document.getElementById("titre").innerText = "Mes Réservations";
    try {
        const res = await fetch(API + "/reservations");
        const toutes = await res.json();
        const miennes = toutes.filter(r => r.client && r.client.idClient === client.idClient);
        let html = `<p><button onclick="afficherVehicules()" style="background:#1a73e8; color:white; border:none; padding:10px 20px; border-radius:20px; cursor:pointer;">+ Nouvelle Réservation</button></p>`;
        if (miennes.length === 0) {
            html += "<p>Tu n'as pas encore de réservation. Clique ci-dessus !</p>";
        } else {
            miennes.forEach(r => {
                const idResa = r.idReservation || r.id;
                const badge = r.statut === "CONFIRMEE" ? "✅ CONFIRMEE" : r.statut === "EN_ATTENTE" ? "⏳ EN_ATTENTE" : r.statut;
                html += `<div style="border:1px solid #ddd; padding:10px; margin:10px; border-radius:10px;">
                    <b>${r.vehicule ? r.vehicule.marque + " " + r.vehicule.modele : "Véhicule"}</b><br>
                    Du ${r.dateDebut} au ${r.dateFin} - ${badge}<br>
                    ${r.statut === "EN_ATTENTE" ? `<button onclick="confirmerResaExistante(${idResa})" style="background:#2e9e4f; color:white; border:none; padding:8px 15px; border-radius:20px; cursor:pointer; margin-top:5px;">Confirmer ✅</button>` : ""}
                </div>`;
            });
        }
        document.getElementById("contenu").innerHTML = html;
    } catch (e) {
        document.getElementById("contenu").innerHTML = "Impossible de joindre le Back !";
    }
}

// Alias pour ne pas planter si un vieux bouton appelle encore ce nom
function afficherReservations() {
    afficherMesReservations();
}

// ===== CORRIGÉ : calendrier au lieu de prompt() =====
async function reserverVehicule(idVehicule) {
    const client = JSON.parse(localStorage.getItem("clientConnecte"));
    if (!client) { afficherEcranAccueil(); return; }
    document.getElementById("titre").innerText = "Nouvelle Réservation";
    document.getElementById("contenu").innerHTML = `
        <div style="border:1px solid #ddd; padding:20px; margin:10px; border-radius:10px; text-align:center;">
            <p><b>Véhicule n° ${idVehicule}</b></p>
            <p>Date début :<br><input id="res-debut" type="date" style="padding:10px; width:90%; margin:5px;"></p>
            <p>Date fin :<br><input id="res-fin" type="date" style="padding:10px; width:90%; margin:5px;"></p>
            <button onclick="confirmerReservation(${idVehicule})" style="background:#1a73e8; color:white; border:none; padding:10px 20px; border-radius:20px; cursor:pointer;">Confirmer la réservation</button>
            <p><a href="#" onclick="afficherVehicules()">← Annuler</a></p>
        </div>
    `;
}

// ===== MODIFIÉ : création directe en CONFIRMEE =====
async function confirmerReservation(idVehicule) {
    const client = JSON.parse(localStorage.getItem("clientConnecte"));
    const dateDebut = document.getElementById("res-debut").value;
    const dateFin = document.getElementById("res-fin").value;

    if (!dateDebut || !dateFin) {
        alert("Choisis les 2 dates avec le calendrier !");
        return;
    }
    if (dateFin < dateDebut) {
        alert("La date de fin doit être après la date de début !");
        return;
    }
    try {
        const res = await fetch(API + "/reservations", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ client: { idClient: client.idClient }, vehicule: { idVehicule: idVehicule }, dateDebut: dateDebut, dateFin: dateFin, statut: "CONFIRMEE" })
        });
        if (res.ok) { alert("Réservation confirmée ! ✅"); afficherMesReservations(); }
        else { alert("Erreur réservation : " + res.status + " - " + await res.text()); }
    } catch (e) {
        alert("Back non lancé !");
    }
}

// ===== NOUVEAU : confirmer une ancienne réservation EN_ATTENTE =====
async function confirmerResaExistante(idReservation) {
    try {
        // On récupère la réservation complète pour ne pas perdre les infos
        const resGet = await fetch(API + "/reservations/" + idReservation);
        if (!resGet.ok) { alert("Impossible de récupérer la réservation"); return; }
        const resa = await resGet.json();
        resa.statut = "CONFIRMEE";

        const res = await fetch(API + "/reservations/" + idReservation, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(resa)
        });
        if (res.ok) { alert("Réservation confirmée ! ✅"); afficherMesReservations(); }
        else { alert("Erreur : " + res.status + " - " + await res.text() + "\nSi ton Back n'a pas de PUT, fais-le en SQL : UPDATE reservation SET statut='CONFIRMEE' WHERE id_reservation=" + idReservation); }
    } catch (e) {
        alert("Back non lancé !");
    }
}