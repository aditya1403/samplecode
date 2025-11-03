package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsCallResult.
 * 
 * <p>About 'wsCallResult' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsCallResult extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsCallResult = new Elementary(root,new ZonedType(5, 0, false));
	
	/**
	 * Instantiate a new WsCallResult with a default record.
	 * @param configuration the configuration
	 */
	public WsCallResult(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsCallResult bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsCallResult(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsCallResult.
	 * @return the wsCallResult attribute reference
	 */
	public ElementaryRangeReference getWsCallResultReference() {
		return wsCallResult.getReference();
	}

	/**
	 * Getter for wsCallResult attribute.
	 * @return wsCallResult attribute
	 */
	public int getWsCallResult() {
		return wsCallResult.getValue();
	}

	/**
	 * Setter for wsCallResult attribute.
	 * @param wsCallResult the new value of wsCallResult
	 */
	public void setWsCallResult(int wsCallResult) {
		this.wsCallResult.setValue(wsCallResult);
	}
}
