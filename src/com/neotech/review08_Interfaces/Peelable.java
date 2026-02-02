package com.neotech.review08_Interfaces;

public interface Peelable {

	// in interface you can only have unimplemented method
	// in interface you can not have constructor
	public abstract void peel();
	
	//  void peel(); -> yukaridaki ile ayni gorevi goruyor
	// cunku interfaces otomatikman public abstract by  default (java) ozelligine sahip
	
	
	
}
