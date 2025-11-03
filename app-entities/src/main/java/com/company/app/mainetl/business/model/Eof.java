package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity Eof.
 * 
 * <p>About 'eof' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class Eof extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary eof = new Elementary(root,new AlphanumericType(1),"N");
	
	/**
	 * Instantiate a new Eof with a default record.
	 * @param configuration the configuration
	 */
	public Eof(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new Eof bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public Eof(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute eof.
	 * @return the eof attribute reference
	 */
	public ElementaryRangeReference getEofReference() {
		return eof.getReference();
	}

	/**
	 * Getter for eof attribute.
	 * @return eof attribute
	 */
	public String getEof() {
		return eof.getValue();
	}

	/**
	 * Setter for eof attribute.
	 * @param eof the new value of eof
	 */
	public void setEof(String eof) {
		this.eof.setValue(eof);
	}
}
