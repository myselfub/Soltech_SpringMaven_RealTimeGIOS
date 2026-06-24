CKEDITOR.editorConfig = function( config ) {
	config.toolbarGroups = [
		{ name: 'editing', groups: [ 'find', 'selection', 'spellchecker', 'editing' ] },
		{ name: 'insert', groups: [ 'insert' ] },
		{ name : 'links', groups: [ 'link' ]},
		{ name: 'paragraph', groups: [ 'list', 'indent', 'align', 'paragraph' ] },
		{ name: 'basicstyles', groups: [ 'basicstyles' ] },
		{ name: 'styles', groups: [ 'styles' ] },
		{ name: 'colors', groups: [ 'colors' ] },
		{ name: 'others', groups: [ 'others' ] },
		{ name: 'about', groups: [ 'about' ] }
	];
//
	config.removeButtons = 'About,Save,Form,Checkbox,Radio,TextField,Textarea,Button,Select,ImageButton,HiddenField,Scayt,Flash,Iframe,'
		+ 'PageBreak,SpecialChar,Smiley,HorizontalRule,Styles,Image,Youtube,SelectAll,Anchor';
	config.allowedContent = false;
	config.tabSpaces = 4;
	config.pasteFromWordDefaultTableBorder = 1;
	config.extraPlugins = 'filetools,uploadwidget,uploadimage';
	config.uploadUrl = '/ckFileUpload';
};