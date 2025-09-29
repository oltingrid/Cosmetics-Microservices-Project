import { useCatalogVM } from '../viewmodel/useCatalogVM';
import './CatalogPage.css';
import React, { useState } from 'react';
import { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import type { ProductItem } from '../model/ProdusDTO';


export default function CatalogPage({ showLogin = true, showReload = true }: { showLogin?: boolean, showReload?: boolean }) {
  const navigate = useNavigate();

  const { produse, loading, reload, searchProduseByName } = useCatalogVM();

  //State for sorting INSIDE the component
  const [sortKey, setSortKey] = useState<'denumire' | 'pretVanzare'>('denumire');
  const [sortOrder, setSortOrder] = useState<'asc' | 'desc'>('asc');
  const [searchTerm, setSearchTerm] = useState('');
  const translations = {
  ro: {
    catalogTitle: "Catalog Produse",
    login: "Login",
    reload: "Reîncarcă",
    searchPlaceholder: "Caută produs după denumire...",
    search: "Caută",
    sortLabel: "Sortare",
    denumire: "Denumire",
    pret: "Preț",
    ascendent: "Ascendent",
    descendent: "Descendent",
    pretLabel: "Preț",
    taraOrigine: "Țara de origine",
    disponibilLa: "Disponibil la magazin",
  },
  en: {
    catalogTitle: "Product Catalog",
    login: "Login",
    reload: "Reload",
    searchPlaceholder: "Search product by name...",
    search: "Search",
    sortLabel: "Sort",
    denumire: "Name",
    pret: "Price",
    ascendent: "Ascending",
    descendent: "Descending",
    pretLabel: "Price",
    taraOrigine: "Country of origin",
    disponibilLa: "Available at store",
  },
  es: {
    catalogTitle: "Catálogo de Productos",
    login: "Iniciar sesión",
    reload: "Recargar",
    searchPlaceholder: "Buscar producto por nombre...",
    search: "Buscar",
    sortLabel: "Ordenar",
    denumire: "Nombre",
    pret: "Precio",
    ascendent: "Ascendente",
    descendent: "Descendente",
    pretLabel: "Precio",
    taraOrigine: "País de origen",
    disponibilLa: "Disponible en tienda",
  },

  fr: {
    catalogTitle: "Catalogue de Produits",
    login: "Se connecter",
    reload: "Recharger",
    searchPlaceholder: "Rechercher un produit par nom...",
    search: "Rechercher",
    sortLabel: "Trier",
    denumire: "Nom",
    pret: "Prix",
    ascendent: "Ascendant",
    descendent: "Descendant",
    pretLabel: "Prix",
    taraOrigine: "Pays d'origine",
    disponibilLa: "Disponible en magasin",
    loading: "Chargement..."
  },
};


const productNameTranslations: Record<string, Record<string, string>> = {
  "Crema hidratanta": {
    ro: "Crema hidratanta",
    en: "Moisturizing cream",
    es: "Crema hidratante",
    fr: "Crème hydratante"
  },
  "Crema de fata": {
    ro: "Crema de fata",
    en: "Face cream",
    es: "Crema de cara",
    fr: "Crème pour le visage"
  },
  "Sampon revitalizant": {
    ro: "Sampon revitalizant",
    en: "Revitalizing shampoo",
    es: "Champú revitalizante",
    fr: "Shampoing revitalisant"
  },
  "Ruj rosu": {
    ro: "Ruj rosu",
    en: "Red lipstick",
    es: "Pintalabios rojo",
    fr: "Rouge à lèvres rouge"
  },
  "Creion dermatograf": {
    ro: "Creion dermatograf",
    en: "Eyeliner pencil",
    es: "Lápiz delineador",
    fr: "Crayon pour les yeux"
  },
  "Gel de dus": {
    ro: "Gel de dus",
    en: "Shower gel",
    es: "Gel de ducha",
    fr: "Gel douche"
  },
  "Masca de fata": {
    ro: "Masca de fata",
    en: "Face mask",
    es: "Mascarilla facial",
    fr: "Masque pour le visage"
  },
  "Balsam Buze ExtraCare": {
    ro: "Balsam Buze ExtraCare",
    en: "ExtraCare lip balm",
    es: "Bálsamo labial ExtraCare",
    fr: "Baume à lèvres ExtraCare"
  },
  "Ser anti-aging": {
    ro: "Ser anti-aging",
    en: "Anti-aging serum",
    es: "Sérum antienvejecimiento",
    fr: "Sérum anti-âge"
  },
  "Fond de ten": {
    ro: "Fond de ten",
    en: "Foundation",
    es: "Base de maquillaje",
    fr: "Fond de teint"
  },
  "Demachiant Natural": {
    ro: "Demachiant Natural",
    en: "Natural cleanser",
    es: "Limpiador natural",
    fr: "Démaquillant naturel"
  }
};

const countryTranslations: Record<string, Record<string, string>> = {
  "Germania": {
    ro: "Germania",
    en: "Germany",
    es: "Alemania",
    fr: "Allemagne"
  },
  "SUA": {
    ro: "SUA",
    en: "USA",
    es: "EE.UU.",
    fr: "États-Unis"
  },
  "UK": {
    ro: "UK",
    en: "UK",
    es: "Reino Unido",
    fr: "Royaume-Uni"
  },
  "Franta": {
    ro: "Franta",
    en: "France",
    es: "Francia",
    fr: "France"
  },
  "Spania": {
    ro: "Spania",
    en: "Spain",
    es: "España",
    fr: "Espagne"
  }
};


const [language, setLanguage] = useState<'ro' | 'en' | 'es' | 'fr'>('ro');
const t = translations[language];

const getTranslatedName = (roName: string) => {
  return productNameTranslations[roName]?.[language] || roName;
};

const getTranslatedCountry = (roCountry: string) => {
  return countryTranslations[roCountry]?.[language] || roCountry;
};

  const handleSearch = () => {
    if (searchTerm.trim() === '') {
      reload();
    } else {
      searchProduseByName(searchTerm);
    }
  };


  return (
    <div className="catalog-container">

      <div className="language-switcher">
        <button onClick={() => setLanguage('ro')}>🇷🇴 Română</button>
        <button onClick={() => setLanguage('en')}>🇬🇧 English</button>
        <button onClick={() => setLanguage('es')}>🇪🇸 Español</button>
        <button onClick={() => setLanguage('fr')}>🇫🇷 Français</button>
      </div>

      <h1 className="catalog-title">{t.catalogTitle}</h1>

      {showLogin && (
        <button className="login-button" onClick={() => navigate('/login')}>
          {t.login}
        </button>
      )}
      
      {loading && <p>Loading...</p>}
      
      {showReload && (
        <button className="reload-button" onClick={reload}>{t.reload}</button>
      )}
      
      <div className="search-controls">
        <input
          type="text"
          placeholder={t.searchPlaceholder}
          value={searchTerm}
          onChange={e => setSearchTerm(e.target.value)}
        />
        <button onClick={handleSearch}>{t.search}</button>
      </div>


      {/*Sorting Controls */}
      <div className="sort-controls">
        <label>{t.sortLabel}:</label>
        <select value={sortKey} onChange={(e) => setSortKey(e.target.value as 'denumire' | 'pretVanzare')}>
          <option value="denumire">{t.denumire}</option>
          <option value="pretVanzare">{t.pret}</option>
        </select>
        <button onClick={() => setSortOrder(sortOrder === 'asc' ? 'desc' : 'asc')}>
          {sortOrder === 'asc' ? t.ascendent : t.descendent}
        </button>
      </div>
      <div className="product-list">
        {[...produse]
          .sort((a, b) => {
              // Get name field from either DTO
              const aName = (a as any).denumire || (a as any).produsDenumire || '';
              const bName = (b as any).denumire || (b as any).produsDenumire || '';

              // Get price field from either DTO
              const aPrice = (a as any).pretVanzare ?? (a as any).produsPretVanzare ?? 0;
              const bPrice = (b as any).pretVanzare ?? (b as any).produsPretVanzare ?? 0;

              if (sortKey === 'denumire') {
                return sortOrder === 'asc' ? aName.localeCompare(bName) : bName.localeCompare(aName);
              } else {
                return sortOrder === 'asc' ? aPrice - bPrice : bPrice - aPrice;
              }
            })
          // .map((p: ProductItem, index) => 
          //   <div key={index} className="product-card">
          //     <h3 className="product-title">
          //     {(p as any).denumire || (p as any).produsDenumire} 
          //     ({(p as any).producatorNume || (p as any).produsProducator})
          //   </h3>
          //   <p className="product-price">
          //     Pret: {(p as any).pretVanzare ?? (p as any).produsPretVanzare} RON
          //   </p>
          //   <p className="product-origin">
          //     Tara de origine: {(p as any).taraOrigine || (p as any).produsOrigine}
          //   </p>

              .map((p: ProductItem, index) => {
                  console.log('Product:', p);
                  console.log('Images field:', p.imagini);

                  return (
                    <div key={index} className="product-card">
                      <h3 className="product-title">
                        {getTranslatedName((p as any).denumire || (p as any).produsDenumire)} 
                        ({(p as any).producatorNume || (p as any).produsProducator})
                      </h3>

                      <p className="product-price">
                       {t.pretLabel}: {(p as any).pretVanzare ?? (p as any).produsPretVanzare} RON
                      </p>
                      <p className="product-origin">
                        {t.taraOrigine}: {getTranslatedCountry((p as any).taraOrigine || (p as any).produsOrigine)}
                      </p>

                      { 'magazinNume' in p && (
                        <p className="product-store">
                          {t.disponibilLa}: {p.magazinNume}
                        </p>
                      )}

                      {p.imagini && p.imagini.length > 0 && (
                        <div className="product-images">
                          {p.imagini.map((url, idx) => (
                            <img
                              key={idx}
                              src={`http://localhost:8081/${url}`}
                              alt={`${'denumire' in p ? p.denumire : p.produsDenumire} - ${idx + 1}`}
                            />
                          ))}
                        </div>
                      )}
                        
                    </div>
                  );
                }) 
                

        //       { 'magazinNume' in p && <p className="product-store">Disponibil la magazin: {p.magazinNume}</p> }

        //       {/* {'magazinNume' in p && (
        //         <p className="product-store">Disponibil la: {p.magazinNume}</p>
        //       )} */}
        //       {p.imagini && p.imagini.length > 0 && (
        //         <div className="product-images">
        //             {p.imagini.map((url, idx) => (
        //             <img
        //               key={idx}
        //               src={`http://localhost:8081/images/${url}`}
        //               alt={`${'denumire' in p ? p.denumire : p.produsDenumire} - ${idx + 1}`}
        //             />
        //           ))}
        //         </div>
        //       )}
        //     </div>
        // ))}
        }
      </div>
    </div>
  );
}
