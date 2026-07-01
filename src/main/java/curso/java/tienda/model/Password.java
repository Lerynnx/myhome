
package curso.java.tienda.model;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Generated("jsonschema2pojo")
public class Password {

    @SerializedName("pws")
    @Expose
    private List<String> pws = null;
    @SerializedName("error")
    @Expose
    private Object error;

    public List<String> getPws() {
        return pws;
    }

    public void setPws(List<String> pws) {
        this.pws = pws;
    }

    public Object getError() {
        return error;
    }

    public void setError(Object error) {
        this.error = error;
    }

}
