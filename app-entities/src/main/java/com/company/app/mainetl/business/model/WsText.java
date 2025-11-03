package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity WsText.
 * 
 * <p>About 'wsText' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsText extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsText = new Elementary(root,new AlphanumericType(100));
	
	/**
	 * Instantiate a new WsText with a default record.
	 * @param configuration the configuration
	 */
	public WsText(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsText bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsText(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsText.
	 * @return the wsText attribute reference
	 */
	public ElementaryRangeReference getWsTextReference() {
		return wsText.getReference();
	}

	/**
	 * Getter for wsText attribute.
	 * @return wsText attribute
	 */
	public String getWsText() {
		return wsText.getValue();
	}

	/**
	 * Setter for wsText attribute.
	 * @param wsText the new value of wsText
	 */
	public void setWsText(String wsText) {
		this.wsText.setValue(wsText);
	}
}
