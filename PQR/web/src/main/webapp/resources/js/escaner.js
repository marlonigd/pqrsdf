/* 
 * Archivo con las funciones específicas para apertura del Applet con el JFrame
 * para escanear imágenes y envío de las partes del PDF creado al managed bean.
 * 
 * También contiene funciones para descarga del archivo PDF.
 */

/*
 * Objeto JsApplet con los métodos para operar con applets y descargar un archivo
 * de <p:fileDownload>
 */
var JsApplet = function() {
    //Atributo del objeto donde se guardará el código HTML del applet (<Applet>) a insertar
    //en la página para que se muestre el JFrame de escanéo de imágenes y creación de PDF.
    var tagAppletCompleto;    
};
/*
 * Método que crea el componente <applet> que carga el .jar con las clases Java
 * necesarias para escanear imágenes y ponerlas en un archivo PDF.
 */
JsApplet.insertarAppletEscaner = function() {
    var abreApplet = '<applet';
    var tagsParametro = '';
    var cierraApplet = '</applet>';

    var protocol = location.protocol;
    var host = location.host;

    var codebase = protocol + '//' + host + '/scaner';

    var atributos = {id: "scanApplet",
        code: 'pantalla.AppletEscaner',
        codebase: "" + codebase, width: 0, height: 0, archive: 'PQREscaner.jar'};
    //var parametros = {printer: "WIA-HP psc 1200"};
    var parametros = {codebase_lookup: "false"};

    //Se asignan los atributos del applet
    for (var atributo in atributos) {
        abreApplet += ' ' + atributo + '="' + atributos[atributo] + '"';
    }

    abreApplet += '>';

    //Se asignan los parámetros del applet
    for (var parametro in parametros) {
        tagsParametro += '<param';
        tagsParametro += ' name="' + parametro + '"';
        tagsParametro += ' value="' + parametros[parametro] + '"';
        tagsParametro += '/>';
    }
    //Se crea el tag del applet
    JsApplet.tagAppletCompleto = abreApplet + tagsParametro + cierraApplet;
};
/*
 * Método que inserta el código HTML del applet para que este se muestre al usuario.
 */
JsApplet.escanear = function() {
    document.getElementById('applet').innerHTML = JsApplet.tagAppletCompleto;
};
/*
 * Método que ejecuta un clic en el botón que contiene al componente <p:fileDownload> en
 * el que se carga un PDF para que pueda ser descargado por el usuario.
 */
JsApplet.descargarPdfEscaneado = function(xhr, status, args) {
    if (null != args.archivoEscanerGenerado && 'undefined' != args.archivoEscanerGenerado) {
        $('.botonDescargaPdfEscaner').click();
    }
};

/* ------------------------------------------------------------
 * Las siguientes funciones y variables globales se usan para
 * recibir información del applet y enviarla al managed bean.
 * ------------------------------------------------------------
 */

/*
 * Variable que determina la cantidad de veces que se pedirá al applet que envíe
 * una parte del archivo PDF separado.
 */
var cantidadImagenesARecibir;

/*
 * Método que establece la cantidad de veces que se pedirá una nueva parte del PDF
 * al applet y hace la solicitud de la primera parte de dicho archivo.
 */
definirCantidadPartes = function(cantidad){
    //Se define la cantidad de partes a recibir
    cantidadImagenesARecibir = cantidad;
    //Se solicita la primera parte del PDF separado al applet
    scanApplet.enviarSiguienteParteArchivo();
}
/*
 * Método que recibe los datos de la parte codificados en Base64 como un
 * String y lo envía al managed bean.
 */
guardarDatosPartePDF = function(datosImagenes) {
    //Se asigna el String recibido al componente vinculado al atributo
    //datosImagen del managed bean EscanerBean
    jQuery("input[id$='escanearImagenEscaneada']").val(datosImagenes);
    //Se ejecuta el clic sobre el botón que llama al método guardarParte()
    //del managed bean EscanerBean
    jQuery("*[id$='botonEnviarDatosImagen'").click();
};
/*
 * Método que se ejecuta una vez el managed bean a guardado la parde del PDF en
 * el List<String> respectivo y que pide una nueva parte al applet o lo elimina. 
 */
enviarSiguienteParteArchivo = function(xhr, status, args) {
    if (null != args.parteGuardada && 'undefined' != args.parteGuardada) {
       //El managed bean ya ha guardado la imagen, por lo tanto se verifica si
       //el applet tiene más imágenes por enviar:
       
       //1. Se resta uno a la cantidad de imágenes esperada
       cantidadImagenesARecibir--;
       
       //2. Si la cantidad de imágenes es mayor que 0, se pide al applet una
       //nueva imagen
        if(cantidadImagenesARecibir > 0){
            //Se solicita una nueva imagen al applet
            scanApplet.enviarSiguienteParteArchivo();
        }else{
            //Si ya no se esperan más imágenes, se destruye el applet y se elimina
            //el código HTML de la página
            terminaEscaneo();
        }
    }
};
/*
 * Método que destruye el applet y borra el código HTML que lo contiene. Además,
 * este método ejecuta el clic en el botón que llamará al método terminaEscaneo()
 * del managed bean EscanerBean.
 */
terminaEscaneo = function(){
    //Se destruye el applet y se borra el componente <applet> de la página
    scanApplet.destroy();
    document.getElementById('applet').innerHTML = "";
    //Se llama al método que armará las partes separadas del PDF y lo enviará
    //a la base de datos
    jQuery("*[id$='botonTerminaEscaneo'").click();
};


//Función que se ejecuta una vez se han cargado todos los componentes DOM 
//de la página HTML y llama a la función que crea el componente <applet>
//contenedor del .jar con las clases necesarias para escanear imágenes y guardarlas
//en un archivo PDF.
jQuery(function(){JsApplet.insertarAppletEscaner();});