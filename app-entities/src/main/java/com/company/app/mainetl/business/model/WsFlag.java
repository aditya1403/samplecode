package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
/**
 * Data simplifier entity WsFlag.
 * 
 * <p>About 'wsFlag' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsFlag extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsFlag = new Elementary(root,new AlphanumericType(6));
	
	/**
	 * Instantiate a new WsFlag with a default record.
	 * @param configuration the configuration
	 */
	public WsFlag(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsFlag bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsFlag(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsFlag.
	 * @return the wsFlag attribute reference
	 */
	public ElementaryRangeReference getWsFlagReference() {
		return wsFlag.getReference();
	}

	/**
	 * Getter for wsFlag attribute.
	 * @return wsFlag attribute
	 */
	public String getWsFlag() {
		return wsFlag.getValue();
	}

	/**
	 * Setter for wsFlag attribute.
	 * @param wsFlag the new value of wsFlag
	 */
	public void setWsFlag(String wsFlag) {
		this.wsFlag.setValue(wsFlag);
	}
}
