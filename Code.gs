const SS_ID = 'REEMPLAZA_CON_ID_DEL_SPREADSHEET';
const SHEET_DATOS = 'Datos';
const SHEET_KPIS = 'KPIs';
const SHEET_ENTORNO = 'Entorno';
const SHEET_FRASES = 'Frases';
const SHEET_SIM = 'Historial simulaciones';

function doGet(e) {
  const action = e.parameter.action || 'status';
  switch(action) {
    case 'status': return text({ ok:true });
    case 'kpis':   return json(getSheetAsObjects(SHEET_KPIS));
    case 'entorno':return json(getSheetAsObjects(SHEET_ENTORNO));
    case 'frases': return json(getFrasesCortas());
    default:       return text({ error:'unknown action' });
  }
}

function doPost(e) {
  const body = JSON.parse(e.postData.contents || '{}');
  const action = body.action;
  if (action === 'appendMovimiento') return json(appendMovimiento(body.movimiento));
  if (action === 'appendSimulacion') return json(appendSimulacion(body.simulacion));
  return json({ error:'unknown action' });
}

function getSheetAsObjects(name) {
  const sh = SpreadsheetApp.openById(SS_ID).getSheetByName(name);
  const values = sh.getDataRange().getValues();
  const headers = values.shift();
  return values.map(row => Object.fromEntries(row.map((v,i)=>[headers[i], v])));
}

function getFrasesCortas() {
  const sh = SpreadsheetApp.openById(SS_ID).getSheetByName(SHEET_FRASES);
  const values = sh.getDataRange().getValues();
  const headers = values.shift();
  return values
    .filter(row => (row[3] || '').toString().toLowerCase() === 'corta')
    .map(row => ({ contexto: row[0], frase: row[1], autor: row[2] }));
}

function appendMovimiento(mov) {
  const sh = SpreadsheetApp.openById(SS_ID).getSheetByName(SHEET_DATOS);
  sh.appendRow([mov.fecha, mov.tipo, mov.categoria, mov.subcategoria, mov.monto, mov.moneda, mov.etiquetas || "", mov.nota || "", mov.fuente || "app"]);
  return { ok:true };
}

function appendSimulacion(sim) {
  const sh = SpreadsheetApp.openById(SS_ID).getSheetByName(SHEET_SIM);
  sh.appendRow([new Date(), sim.escenario, JSON.stringify(sim.acciones), JSON.stringify(sim.kpis), sim.metaAjustada, sim.estadoGlobal, sim.comentarioAI]);
  return { ok:true };
}

function json(o){ return ContentService.createTextOutput(JSON.stringify(o)).setMimeType(ContentService.MimeType.JSON); }
function text(o){ return ContentService.createTextOutput(JSON.stringify(o)); }
