"""Apply the selected filters, alternatives and native Item Bowl restoration."""
import json
from pathlib import Path

BOWLS={"pastel:item_bowl_"+name for name in ["calcite","basalt","enlightenment"]}

def apply(module):
    module=Path(module);res=module/"src/main/resources";work=module/"texture-work"
    plan=json.loads((work/"filters_058/plan.json").read_text(encoding="utf-8"))
    restored={path for path in plan if "item_bowl" in path}
    def write(path,value):
        path.parent.mkdir(parents=True,exist_ok=True)
        path.write_text(json.dumps(value,ensure_ascii=False,indent=2)+"\n",encoding="utf-8")
    for name in [".removed_recipes.json",".removed_data.json"]:
        path=work/name;values=json.loads(path.read_text(encoding="utf-8"));write(path,[v for v in values if v not in restored])
    path=work/".pastel_finalized.json";value=json.loads(path.read_text(encoding="utf-8"))
    value["removed_ids"]=[v for v in value["removed_ids"] if v not in BOWLS]
    value["disabled_recipes"]=[v for v in value["disabled_recipes"] if v not in restored];write(path,value)
    path=res/"removed_items.json";write(path,[v for v in json.loads(path.read_text(encoding="utf-8")) if v not in BOWLS])
    path=res/"merged_items.json";value=json.loads(path.read_text(encoding="utf-8"));write(path,{k:v for k,v in value.items() if k not in BOWLS})
    for name in ["data/c/tags/item/hidden_from_recipe_viewers.json","data/emi/tag/exclusions/hidden.json"]:
        path=res/name
        if path.exists():
            value=json.loads(path.read_text(encoding="utf-8"));value["values"]=[v for v in value.get("values",[]) if (v.get("id") if isinstance(v,dict) else v) not in BOWLS];write(path,value)
    for name,value in plan.items():write(res/name,value)

if __name__=="__main__":
    import sys
    apply(sys.argv[1])
