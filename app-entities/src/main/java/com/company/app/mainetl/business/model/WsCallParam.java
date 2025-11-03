package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsCallParam.
 * 
 * <p>About 'wsCallParam' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsCallParam extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsCallParam = new Elementary(root,new ZonedType(5, 0, false));
	
	/**
	 * Instantiate a new WsCallParam with a default record.
	 * @param configuration the configuration
	 */
	public WsCallParam(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsCallParam bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsCallParam(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsCallParam.
	 * @return the wsCallParam attribute reference
	 */
	public ElementaryRangeReference getWsCallParamReference() {
		return wsCallParam.getReference();
	}

	/**
	 * Getter for wsCallParam attribute.
	 * @return wsCallParam attribute
	 */
	public int getWsCallParam() {
		return wsCallParam.getValue();
	}

	/**
	 * Setter for wsCallParam attribute.
	 * @param wsCallParam the new value of wsCallParam
	 */
	public void setWsCallParam(int wsCallParam) {
		this.wsCallParam.setValue(wsCallParam);
	}
}
